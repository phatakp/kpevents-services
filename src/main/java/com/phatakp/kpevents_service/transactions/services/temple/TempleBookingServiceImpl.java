package com.phatakp.kpevents_service.transactions.services.temple;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.services.MemberService;
import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanBooking;
import com.phatakp.kpevents_service.transactions.models.temple.TempleBooking;
import com.phatakp.kpevents_service.transactions.repositories.TxnRepository;
import com.phatakp.kpevents_service.transactions.utils.*;
import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class TempleBookingServiceImpl implements TempleBookingService {
    private final TxnRepository txnRepository;
    private final TempleItemService templeItemService;
    private final MemberService memberService;
    private final UserService userService;

    /**
     * @return List of Temple Txns
     */
    @Override
    public List<TxnResponseDTO> findTempleBookings(String loggedInUserId) {
        memberService.isMember(loggedInUserId,Committee.TEMPLE,true);
        return txnRepository.getTempleBookings()
                .stream()
                .map(TxnMapper::mapToResponseDTO)
                .toList();
    }

    /**
     * @param txnId ID of transaction
     */
    @Override
    @Transactional
    public void confirmTempleBooking(String txnId, String loggedInUserId) {
        userService.assertIsAdmin(loggedInUserId,"confirm temple booking");
        var txn= txnRepository.findTempleTxnById(txnId).orElseThrow(()->
                new APIException("Temple Txn Not Found with id: "+txnId, HttpStatus.NOT_FOUND));
        for (var booking: txn.getTempleBookings()) {
            booking.setIsConfirmed(true);
        }
        txnRepository.save(txn);
    }

    /**
     * @param request Details for temple booking
     * @return TxnResponse
     */
    @Override
    @Transactional
    public TxnResponseDTO addNewTempleBooking(TempleBookingRequestDTO request) {
        var txnUser = userService.getUserByClerkId(request.getUserId());
        var txn = TxnMapper.mapToTxn(request);
        txn.setTxnUser(txnUser);
        txn.setLogUser(txnUser);
        var bookings=new ArrayList<TempleBooking>();

        for (var item: request.getItems()) {
            var templeItem = templeItemService.getItemById(item.getId());
            var availableAmt = templeItem.getAmount()-templeItem.getBookedAmt();
            if (!Objects.equals(templeItem.getBookedAmt(), item.getBookedAmt()) ||
             availableAmt < item.getReqAmount()) {
                throw new APIException("Item already booked by someone "+ item.getItemName(),HttpStatus.BAD_REQUEST);
            }
            var booking = TempleMapper.mapToBooking(request, item, templeItem, txn);
            bookings.add(booking);
        }
        txn.setTempleBookings(bookings);
        var savedTxn=txnRepository.save(txn);
        return TxnMapper.mapToResponseDTO(savedTxn);
    }
}
