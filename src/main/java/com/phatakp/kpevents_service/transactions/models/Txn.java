package com.phatakp.kpevents_service.transactions.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanBooking;
import com.phatakp.kpevents_service.transactions.models.temple.TempleBooking;
import com.phatakp.kpevents_service.users.models.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Table(name="transactions")
public class Txn {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private String id;

    private String description;

    @NotNull(message = "Amount is required")
    private Float amount;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Committee is required")
    @Enumerated(EnumType.STRING)
    private Committee committee;

    @NotNull(message = "Year is required")
    private Short year;

    @NotNull(message = "Txn Type is required")
    @Enumerated(EnumType.STRING)
    private TxnType txnType;

    @Enumerated(EnumType.STRING)
    private TxnSubType txnSubType;

    @NotNull(message = "Txn Mode is required")
    @Enumerated(EnumType.STRING)
    private TxnMode txnMode;

    private String trfId;

    @CreationTimestamp
    @JsonIgnore
    @ToString.Exclude
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "txn_user_id")
    @JsonIgnore
    @ToString.Exclude
    private User txnUser;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "log_user_id")
    @JsonIgnore
    @ToString.Exclude
    private User logUser;

    @OneToOne(mappedBy = "txn", cascade = CascadeType.ALL)
    @JsonIgnore
    private Donation donation;


    @OneToMany(mappedBy = "txn", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnore
    private List<AnnadaanBooking> annadaanBookings = new ArrayList<>();

    @OneToMany(mappedBy = "txn", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnore
    private List<TempleBooking> templeBookings = new ArrayList<>();




    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Txn txn = (Txn) o;
        return getId() != null && Objects.equals(getId(), txn.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
