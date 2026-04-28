package com.phatakp.kpevents_service.transactions.repositories.annadaan;

import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanItem;
import jakarta.persistence.LockModeType;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnnadaanItemRepository extends JpaRepository<AnnadaanItem, Long> {

    @Query(value = "select i from AnnadaanItem i " +
            "left join  fetch i.annadaanBookings b " +
            "order by i.itemName ")
    List<AnnadaanItem> getAnnadaanItems();


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(value = "select i from AnnadaanItem i " +
            "left join fetch i.annadaanBookings b " +
            "where i.id=:id ")
    Optional<AnnadaanItem> findAnnadaanItemById(Long id);

    Optional<AnnadaanItem> findAnnadaanItemByItemName(@NotNull(message = "Item Name is required") String itemName);
}
