package com.phatakp.kpevents_service.transactions.utils;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.dtos.TxnRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.transactions.models.TxnMode;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.users.utils.UserMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

@Component
public class TxnMapper {
    public static TxnResponseDTO mapToResponseDTO(Txn txn) {
        var donation = txn.getTxnType().equals(TxnType.DONATION) && txn.getTxnSubType()==null
                ? DonationMapper.mapToDTO(txn.getDonation())
                : null;
        var annadaanBookings = txn.getTxnSubType()!=null && txn.getTxnSubType().equals(TxnSubType.ANNADAAN)
                ? txn.getAnnadaanBookings()
                .stream()
                .map(AnnadaanMapper::mapToBookingDTO)
                .toList()
                : null;
        var templeBookings = txn.getTxnSubType()!=null && txn.getTxnSubType().equals(TxnSubType.ITEMIZED)
                ? txn.getTempleBookings()
                .stream()
                .map(TempleMapper::mapToBookingDTO)
                .toList()
                : null;

        return TxnResponseDTO.builder()
                .id(txn.getId())
                .description(txn.getDescription())
                .amount(txn.getAmount())
                .date(txn.getDate())
                .committee(txn.getCommittee())
                .year(txn.getYear())
                .txnType(txn.getTxnType())
                .txnSubType(txn.getTxnSubType())
                .txnMode(txn.getTxnMode())
                .createdAt(txn.getCreatedAt())
                .donation(donation)
                .trfId(txn.getTxnType().equals(TxnType.TRANSFER)?txn.getTrfId():null)
                .logUser(UserMapper.mapToShortDTO(txn.getLogUser()))
                .txnUser(UserMapper.mapToShortDTO(txn.getTxnUser()))
                .annadaanBookings(annadaanBookings)
                .templeBookings(templeBookings)
                .build();
    }

    public static Txn mapToTxn(TxnRequestDTO request, Boolean negateAmt) {
        return Txn.builder()
                .description(request.getDescription())
                .amount(negateAmt ? request.getAmount() * -1 : request.getAmount())
                .date(request.getDate())
                .committee(request.getCommittee())
                .year(request.getYear())
                .txnType(request.getTxnType())
                .txnSubType(request.getTxnSubType())
                .txnMode(request.getTxnMode())
                .trfId(request.getTxnType().equals(TxnType.TRANSFER)? UUID.randomUUID().toString():null)
                .build();
    }

    public static Txn mapToTxn(Txn txn,TxnRequestDTO request, Boolean negateAmt) {
        txn.setDescription(request.getDescription());
        txn.setAmount(negateAmt ? request.getAmount() * -1 : request.getAmount());
        txn.setDate(request.getDate());
        txn.setTxnSubType(request.getTxnSubType());
        txn.setTxnMode(request.getTxnMode());
        return txn;
    }

    public static Txn mapToTxn(AnnadaanBookingRequestDTO request) {
        return Txn.builder()
                .amount(request.getTotAmount())
                .date(LocalDate.now())
                .committee(Committee.CULTURAL)
                .year(request.getYear())
                .txnType(TxnType.DONATION)
                .txnSubType(TxnSubType.ANNADAAN)
                .txnMode(TxnMode.ONLINE)
                .build();
    }


    public static Txn mapToTxn(TempleBookingRequestDTO request) {
        return Txn.builder()
                .amount(request.getTotAmount())
                .date(LocalDate.now())
                .committee(Committee.TEMPLE)
                .year((short) 2025)
                .txnType(TxnType.DONATION)
                .txnSubType(TxnSubType.ITEMIZED)
                .txnMode(TxnMode.ONLINE)
                .build();
    }
}
