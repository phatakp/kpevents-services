package com.phatakp.kpevents_service.transactions.dtos;


public record CommitteeBalanceDTO(
        String committee,
        Short year,
        String txnType,
        String txnSubType,
        Float amount
) {
}
