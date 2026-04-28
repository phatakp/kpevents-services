package com.phatakp.kpevents_service.transactions.services;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.dtos.*;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import jakarta.validation.Valid;

import java.util.List;

public interface TxnService {
    List<TxnResponseDTO> addTransaction(@Valid TxnRequestDTO request,
                                        String loggedInUserId);

    List<TxnResponseDTO> updateTransaction(String txnId,
                                     @Valid TxnRequestDTO request,
                                     String loggedInUserId);

    List<TxnResponseDTO> getTransactions(Committee committee,
                                         TxnType txnType,
                                         Short year,
                                         TxnSubType txnSubType);

    void deleteTxn(String txnId, String loggedInUserId);

    List<CommitteeBalanceDTO> getCurrentBalanceByCommittee();

    List<UserBalanceDTO> getCurrentBalanceByUser();

    List<DonationStatDTO> getDonationsStatsByBuilding();
}
