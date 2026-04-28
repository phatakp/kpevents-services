package com.phatakp.kpevents_service.transactions.repositories;

import com.phatakp.kpevents_service.transactions.models.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonationRepository extends JpaRepository<Donation, String> {
}
