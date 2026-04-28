package com.phatakp.kpevents_service.transactions.models.annadaan;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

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
@Table(name="annadaan_items")
public class AnnadaanItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String itemName;

    @NotNull
    private Float price;

    @NotNull
    private Float quantity;

    @NotNull
    private Float amount;


    @OneToMany(mappedBy = "annadaanItem", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    @ToString.Exclude
    private List<AnnadaanBooking> annadaanBookings = new ArrayList<>();

    @JsonIgnore
    public Float getBookedQty(Short year){
        return this.getAnnadaanBookings()
                .stream()
                .filter(annadaanBooking -> annadaanBooking.getYear().equals(year))
                .reduce(0.0f,
                        (partSum,i)->i.getQuantity()+partSum,Float::sum);
    }

    @JsonIgnore
    public Float getBookedAmt(Short year){
        return this.getAnnadaanBookings()
                .stream()
                .filter(annadaanBooking -> annadaanBooking.getYear().equals(year))
                .reduce(0.0f,
                        (partSum,i)->i.getAmount()+partSum,Float::sum);
    }


    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        AnnadaanItem that = (AnnadaanItem) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
