package com.phatakp.kpevents_service.transactions.services;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.services.MemberService;
import com.phatakp.kpevents_service.transactions.dtos.*;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.transactions.repositories.TxnRepository;
import com.phatakp.kpevents_service.transactions.utils.DonationMapper;
import com.phatakp.kpevents_service.transactions.utils.TxnMapper;
import com.phatakp.kpevents_service.transactions.utils.TxnUtil;
import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class TxnServiceImpl implements TxnService {
    private final TxnRepository txnRepository;
    private final MemberService memberService;
    private final UserService userService;

    /**
     * @param request Details for transaction
     * @return TxnResponseDTO
     */
    @Override
    @Transactional
    public List<TxnResponseDTO> addTransaction(TxnRequestDTO request, String loggedInUserId) {
        memberService.isMember(loggedInUserId,request.getCommittee(), true);
        memberService.isMember(request.getFromUserId(), request.getCommittee(), true);
        var logUser = userService.getUserByClerkId(loggedInUserId);
        var txnUser = userService.getUserByClerkId(request.getFromUserId());


        TxnUtil.validateAmount(request.getAmount());
        if (request.getTxnSubType()!= null) {
            TxnUtil.validateTxnSubType(request.getTxnSubType());
        }
        TxnUtil.validateDonation(request);
        TxnUtil.validateExpense(request);
        TxnUtil.validateTransfer(request);

        var txn = TxnMapper.mapToTxn(request, !request.getTxnType().equals(TxnType.DONATION));
        txn.setLogUser(logUser);
        txn.setTxnUser(txnUser);

        if (request.getTxnType().equals(TxnType.DONATION) &&
        request.getTxnSubType()==null) {
            var donation = DonationMapper.mapToEntity(request, txn);
            txn.setDonation(donation);
        }

        if (request.getTxnType().equals(TxnType.TRANSFER)) {
            memberService.isMember(request.getToUserId(), request.getCommittee(), true);
            var toTxnUser = userService.getUserByClerkId(request.getToUserId());
            var txn2 = TxnMapper.mapToTxn(request,false);
            txn2.setLogUser(logUser);
            txn2.setTxnUser(toTxnUser);
            txn.setDescription("Transferred to " + toTxnUser.getFullInfo());
            txn2.setDescription("Received from " + txnUser.getFullInfo());
            txn2.setTrfId(txn.getTrfId());
            var txns = txnRepository.saveAll(List.of(txn, txn2));
            return txns.stream().map(TxnMapper::mapToResponseDTO).toList();
        } else {
            txn.setTrfId(null);
        }
        var savedTxn = txnRepository.save(txn);
        return List.of(TxnMapper.mapToResponseDTO(savedTxn));
    }



    /**
     * @param txnId ID of transaction
     * @param request details to transaction to be updated
     * @return TxnResponseDTO
     */
    @Override
    @Transactional
    public List<TxnResponseDTO> updateTransaction(String txnId, TxnRequestDTO request, String loggedInUserId) {
        userService.assertIsAdmin(loggedInUserId,"update transaction");
        memberService.isMember(request.getFromUserId(), request.getCommittee(), true);
        var txn = txnRepository.findById(txnId).orElse(null);
        if (txn == null) {
            throw new APIException("Txn not found with id: " + txnId, HttpStatus.NOT_FOUND);
        }


        var logUser = userService.getUserByClerkId(loggedInUserId);
        var txnUser = userService.getUserByClerkId(request.getFromUserId());

        TxnUtil.validateAmount(request.getAmount());
        TxnUtil.validateTxnType(request,txn);
        TxnUtil.validateCommittee(request,txn);
        TxnUtil.validateYear(request,txn);
        if (request.getTxnSubType()!=null) {
            TxnUtil.validateTxnSubType(request.getTxnSubType());
        }
        TxnUtil.validateDonation(request);
        TxnUtil.validateExpense(request);
        TxnUtil.validateTransfer(request);

        var updatedTxn = TxnMapper.mapToTxn(txn,request, !request.getTxnType().equals(TxnType.DONATION));
        updatedTxn.setLogUser(logUser);
        updatedTxn.setTxnUser(txnUser);

        if (request.getTxnType().equals(TxnType.DONATION) &&
                request.getTxnSubType()==null) {
            var donation = DonationMapper.mapToEntity(txn,request);
            txn.setDonation(donation);
        }

        if (request.getTxnType().equals(TxnType.TRANSFER)) {
            memberService.isMember(request.getToUserId(), request.getCommittee(), true);
            var toTxnUser = userService.getUserByClerkId(request.getToUserId());
            var txn2 = txnRepository.getSecondLegOfTransfer(txn.getTrfId(),txn.getId());
            if (txn2 == null) {
                throw new APIException("Transfer leg not found with trfid: " + txn.getTrfId(),HttpStatus.NOT_FOUND);
            }
            var updatedTxn2 = TxnMapper.mapToTxn(txn2,request, false);
            updatedTxn2.setLogUser(logUser);
            updatedTxn2.setTxnUser(toTxnUser);
            updatedTxn.setDescription("Transferred to " + toTxnUser.getFullInfo());
            updatedTxn2.setDescription("Received from " + txnUser.getFullInfo());
            var txns = txnRepository.saveAll(List.of(updatedTxn, updatedTxn2));
            return txns.stream().map(TxnMapper::mapToResponseDTO).toList();
        }

        var savedTxn = txnRepository.save(txn);
        return List.of(TxnMapper.mapToResponseDTO(savedTxn));
    }



    /**
     * @param committee Name of committee
     * @param txnType Type of transaction
     * @param year year for which transactions required
     * @param txnSubType optional SubType of transaction
     * @return List of transactions
     */
    @Override
    public List<TxnResponseDTO> getTransactions(Committee committee,
                                                TxnType txnType,
                                                Short year,
                                                TxnSubType txnSubType) {
        if (txnType.equals(TxnType.DONATION)) {
            if (txnSubType==null) {
                return txnRepository.getDonations(committee, year)
                        .stream()
                        .map(TxnMapper::mapToResponseDTO)
                        .toList();
            } else if (txnSubType.equals(TxnSubType.ANNADAAN)) {
                return txnRepository.getAnnadaanBookings(year)
                        .stream()
                        .map(TxnMapper::mapToResponseDTO)
                        .toList();
            } else if (txnSubType.equals(TxnSubType.ITEMIZED)) {
                return txnRepository.getTempleBookings()
                        .stream()
                        .map(TxnMapper::mapToResponseDTO)
                        .toList();
            }
        }
        return txnRepository.getExpenseOrTransfers(committee, txnType,year)
                .stream()
                .map(TxnMapper::mapToResponseDTO)
                .sorted(Comparator.comparing(TxnResponseDTO::getDate,Comparator.reverseOrder()))
                .toList();
    }

    /**
     * @param txnId ID of transaction to be deleted
     * @param loggedInUserId ID of loggedIn User
     */
    @Override
    @Transactional
    public void deleteTxn(String txnId, String loggedInUserId) {
        userService.assertIsAdmin(loggedInUserId,"delete txn");
        var txn = txnRepository.findById(txnId).orElse(null);
        if (txn == null) {
            throw new APIException("Txn not found with id: " + txnId,HttpStatus.NOT_FOUND);
        }
        if (txn.getTxnType().equals(TxnType.TRANSFER)) {
            var txn2 = txnRepository.getSecondLegOfTransfer(txn.getTrfId(), txn.getId());
            if (txn2 == null) {
                throw new APIException("Transfer leg not found with trfid: " + txn.getTrfId(),HttpStatus.NOT_FOUND);
            }
            txnRepository.deleteAll(List.of(txn,txn2));
        } else {
            txnRepository.delete(txn);
        }
    }

    /**
     * @return Committee Balances
     */
    @Override
    public List<CommitteeBalanceDTO> getCurrentBalanceByCommittee() {
        return txnRepository.getCommitteeBalances();
    }

    /**
     * @return User Balances by Committee and Txn Types
     */
    @Override
    public List<UserBalanceDTO> getCurrentBalanceByUser() {

        return txnRepository.getUserBalances();
    }

    @Override
    public List<DonationStatDTO> getDonationsStatsByBuilding() {
        return txnRepository.getDonationStatsGroupByBuilding();
    }
}
