package com.phatakp.kpevents_service.transactions.dtos;

import lombok.Builder;


@Builder
public record DonationDTO(
        String id,
        String donorName,
        String flatNumber,
        Short quantity
) {
}
