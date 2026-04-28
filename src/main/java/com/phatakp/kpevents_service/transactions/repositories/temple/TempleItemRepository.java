package com.phatakp.kpevents_service.transactions.repositories.temple;

import com.phatakp.kpevents_service.transactions.models.temple.TempleItem;
import jakarta.persistence.LockModeType;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TempleItemRepository extends JpaRepository<TempleItem, Long> {

    @Query(value = "select i from TempleItem i " +
            "left join fetch i.templeBookings b " +
            "order by i.itemName ")
    List<TempleItem> getTempleItems();


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(value = "select i from TempleItem i " +
            "left join fetch i.templeBookings b " +
            "where i.id=:id ")
    Optional<TempleItem> findTempleItemById(Long id);

    Optional<TempleItem> findTempleItemByItemName(@NotNull(message = "Item Name is required") String itemName);
}
