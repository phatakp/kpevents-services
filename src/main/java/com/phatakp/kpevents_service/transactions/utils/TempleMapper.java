package com.phatakp.kpevents_service.transactions.utils;

import com.phatakp.kpevents_service.transactions.dtos.annadaan.*;
import com.phatakp.kpevents_service.transactions.dtos.temple.*;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.transactions.models.temple.TempleBooking;
import com.phatakp.kpevents_service.transactions.models.temple.TempleItem;
import org.springframework.stereotype.Component;


@Component
public class TempleMapper {

    public static TempleBookingDTO mapToBookingDTO(TempleBooking booking) {
        if (booking == null) {
            return null;
        }

        return TempleBookingDTO.builder()
                .id(booking.getId())
                .itemName(booking.getTempleItem().getItemName())
                .bookingName(booking.getBookingName())
                .flatNumber(booking.getBuilding().toString() + "-" + booking.getFlat())
                .amount(booking.getAmount())
                .isConfirmed(booking.getIsConfirmed())
                .build();
    }

    public static TempleItemDTO mapToItemRespDTO(TempleItem item) {
        var bookedAmt = item.getBookedAmt();
        return TempleItemDTO.builder()
                .id(item.getId())
                .itemName(item.getItemName())
                .totAmount(item.getAmount())
                .bookedAmount(item.getBookedAmt())
                .isAvailable(bookedAmt < item.getAmount())
                .build();
    }

    public static TempleItem mapToEntity(TempleItemRequestDTO request) {
        return TempleItem.builder()
                .itemName(request.getItemName())
                .amount(request.getAmount())
                .build();
    }

    public static TempleItem updateEntity(TempleItemRequestDTO request, TempleItem item) {
        item.setItemName(request.getItemName());
        item.setAmount(request.getAmount());
        return item;
    }

    public static TempleBooking mapToBooking(TempleBookingRequestDTO request,
                                             TempleItemShortDTO item,
                                             TempleItem templeItem,
                                             Txn txn) {
        return TempleBooking.builder()
                .flat(request.getFlat())
                .building(request.getBuilding())
                .bookingName(request.getBookingName())
                .amount(item.getReqAmount())
                .isConfirmed(false)
                .templeItem(templeItem)
                .txn(txn)
                .build();
    }
}
