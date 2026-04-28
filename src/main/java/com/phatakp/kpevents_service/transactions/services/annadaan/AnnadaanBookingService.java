package com.phatakp.kpevents_service.transactions.services.annadaan;

import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface AnnadaanBookingService {
    List<TxnResponseDTO> findAnnadaanBookingsByYear(Short year, String loggedInUserId);

    void confirmAnnadaanBooking(String txnId, String loggedInUserId);

    TxnResponseDTO addNewAnnadaanBooking(@Valid AnnadaanBookingRequestDTO request);
}
