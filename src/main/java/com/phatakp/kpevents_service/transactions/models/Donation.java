package com.phatakp.kpevents_service.transactions.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.phatakp.kpevents_service.users.models.Building;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.util.Objects;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Table(name="donations")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "txn_id") // Join column name matches the primary key name
    @JsonIgnore
    @ToString.Exclude
    private Txn txn;

    @Column(nullable = false)
    private String donorName;

    @Enumerated(EnumType.STRING)
    private Building building;

    @Column(nullable = false)
    private Short flat;

    private Short quantity;

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Donation donation = (Donation) o;
        return getId() != null && Objects.equals(getId(), donation.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
