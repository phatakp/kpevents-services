package com.phatakp.kpevents_service.transactions.utils;

import com.phatakp.kpevents_service.transactions.dtos.DonationDTO;
import com.phatakp.kpevents_service.transactions.dtos.TxnRequestDTO;
import com.phatakp.kpevents_service.transactions.models.Donation;
import com.phatakp.kpevents_service.transactions.models.Txn;
import org.springframework.stereotype.Component;

@Component
public class DonationMapper {


    public static Donation mapToEntity(TxnRequestDTO request, Txn txn) {
        return Donation.builder()
                .txn(txn)
                .donorName(request.getDonorName())
                .building(request.getBuilding())
                .flat(request.getFlat())
                .quantity(request.getQuantity())
                .build();
    }

    public static DonationDTO mapToDTO(Donation donation) {
        if (donation == null) {
            return null;
        }
        return DonationDTO.builder()
                .id(donation.getId())
                .donorName(donation.getDonorName())
                .flatNumber(donation.getBuilding() + "-" + donation.getFlat())
                .quantity(donation.getQuantity())
                .build();
    }

    public static Donation mapToEntity(Txn txn, TxnRequestDTO request) {
        var donation = txn.getDonation();
        donation.setDonorName(request.getDonorName());
        donation.setFlat(request.getFlat());
        donation.setBuilding(request.getBuilding());
        donation.setQuantity(request.getQuantity());

        return donation;
    }
}
