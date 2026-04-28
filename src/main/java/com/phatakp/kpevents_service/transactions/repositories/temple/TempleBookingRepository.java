package com.phatakp.kpevents_service.transactions.repositories.temple;

import com.phatakp.kpevents_service.transactions.models.temple.TempleBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TempleBookingRepository extends JpaRepository<TempleBooking, String> {
}
