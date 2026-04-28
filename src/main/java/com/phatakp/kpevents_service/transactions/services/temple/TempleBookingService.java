package com.phatakp.kpevents_service.transactions.services.temple;

import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleBookingRequestDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface TempleBookingService {
    List<TxnResponseDTO> findTempleBookings(String loggedInUserId);

    void confirmTempleBooking(String txnId, String loggedInUserId);

    TxnResponseDTO addNewTempleBooking(@Valid TempleBookingRequestDTO request);
}
