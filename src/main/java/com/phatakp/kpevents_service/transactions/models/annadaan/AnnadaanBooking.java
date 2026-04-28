package com.phatakp.kpevents_service.transactions.models.annadaan;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.users.models.Building;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.extern.jackson.Jacksonized;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Table(name="annadaan_bookings")
public class AnnadaanBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotNull
    @Column(nullable = false)
    private String bookingName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Building building;

    @NotNull
    private Short flat;

    @NotNull
    private Float quantity;

    @NotNull
    private Float amount;

    @NotNull
    private Boolean isConfirmed = false;

    @NotNull
    private Short year;

    @CreationTimestamp
    private LocalDateTime createdAt;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private AnnadaanItem annadaanItem;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "txn_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private Txn txn;

}
