package com.phatakp.kpevents_service.transactions.repositories.annadaan;

import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnadaanBookingRepository extends JpaRepository<AnnadaanBooking, String> {
}
