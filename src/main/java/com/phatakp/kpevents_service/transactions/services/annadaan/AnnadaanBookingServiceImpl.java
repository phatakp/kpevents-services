package com.phatakp.kpevents_service.transactions.services.annadaan;

import com.phatakp.kpevents_service.control.ControlRepository;
import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.services.MemberService;
import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanBooking;
import com.phatakp.kpevents_service.transactions.repositories.TxnRepository;
import com.phatakp.kpevents_service.transactions.repositories.annadaan.AnnadaanBookingRepository;
import com.phatakp.kpevents_service.transactions.utils.AnnadaanMapper;
import com.phatakp.kpevents_service.transactions.utils.TxnMapper;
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
public class AnnadaanBookingServiceImpl implements AnnadaanBookingService{
    private final TxnRepository txnRepository;
    private final AnnadaanItemService annadaanItemService;
    private final MemberService memberService;
    private final UserService userService;
    private final AnnadaanBookingRepository annadaanBookingRepository;
    private final ControlRepository controlRepository;

    /**
     * @param year Year of Annadaan
     * @return List of annadaan Txns
     */
    @Override
    public List<TxnResponseDTO> findAnnadaanBookingsByYear(Short year, String loggedInUserId) {
        memberService.isMember(loggedInUserId, Committee.CULTURAL, true);
        return txnRepository.getAnnadaanBookings(year)
                .stream()
                .map(TxnMapper::mapToResponseDTO)
                .toList();
    }

    /**
     * @param txnId Id of transaction
     */
    @Override
    @Transactional
    public void confirmAnnadaanBooking(String txnId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"approve member");
        var txn= txnRepository.findAnnadaanTxnById(txnId).orElseThrow(()->
                new APIException("Annadaan Txn Not Found with id: "+txnId, HttpStatus.NOT_FOUND));
        for (var booking: txn.getAnnadaanBookings()) {
            booking.setIsConfirmed(true);
        }
        txnRepository.save(txn);
    }

    /**
     * @param request Details for annadaan booking
     * @return TxnResponse
     */
    @Override
    @Transactional
    public TxnResponseDTO addNewAnnadaanBooking(AnnadaanBookingRequestDTO request) {
        var control = controlRepository.findFirstByActiveYear(request.getYear())
                .orElseThrow(()->new APIException("Booking is not active for year: "+request.getYear(), HttpStatus.BAD_REQUEST));
        if (control.getIsAnnadaanActive()) {
            throw  new APIException("Booking is not active for year: "+request.getYear(), HttpStatus.BAD_REQUEST);
        }

        var txnUser = userService.getUserByClerkId(request.getUserId());
        var txn = TxnMapper.mapToTxn(request);
        txn.setTxnUser(txnUser);
        txn.setLogUser(txnUser);
        var bookings=new ArrayList<AnnadaanBooking>();
        for (var item: request.getItems()) {
            var annadaanItem = annadaanItemService.getItemById(item.getId());

            var availableQty = annadaanItem.getQuantity()-annadaanItem.getBookedQty(request.getYear());
            if (!Objects.equals(annadaanItem.getBookedQty(request.getYear()), item.getBookedQty()) ||
             availableQty < item.getReqQuantity()) {
                throw new APIException("Item already booked by someone "+ item.getItemName(),HttpStatus.BAD_REQUEST);
            }
            var booking = AnnadaanMapper.mapToBooking(request, item,annadaanItem,txn);
            bookings.add(booking);
        }
        txn.setAnnadaanBookings(bookings);
        var savedTxn = txnRepository.save(txn);
        return TxnMapper.mapToResponseDTO(savedTxn);
    }
}
