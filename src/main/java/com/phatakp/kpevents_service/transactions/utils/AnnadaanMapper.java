package com.phatakp.kpevents_service.transactions.utils;

import com.phatakp.kpevents_service.transactions.dtos.annadaan.*;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanBooking;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class AnnadaanMapper {

    public static AnnadaanBookingDTO mapToBookingDTO(AnnadaanBooking booking) {
        if (booking == null) {
            return null;
        }

        return AnnadaanBookingDTO.builder()
                .id(booking.getId())
                .itemName(booking.getAnnadaanItem().getItemName())
                .bookingName(booking.getBookingName())
                .flatNumber(booking.getBuilding().toString() + "-" + booking.getFlat())
                .quantity(booking.getQuantity())
                .amount(booking.getAmount())
                .isConfirmed(booking.getIsConfirmed())
                .build();
    }

    public static AnnadaanItemDTO mapToItemRespDTO(AnnadaanItem item, Short year) {
        var bookedQty = item.getBookedQty(year);
        return AnnadaanItemDTO.builder()
                .id(item.getId())
                .itemName(item.getItemName())
                .price(item.getPrice())
                .totAmount(item.getAmount())
                .totQuantity(item.getQuantity())
                .bookedAmount(item.getBookedAmt(year))
                .bookedQuantity(bookedQty)
                .isAvailable(bookedQty < item.getQuantity())
                .build();
    }

    public static AnnadaanItem mapToEntity(AnnadaanItemRequestDTO request) {
        return AnnadaanItem.builder()
                .itemName(request.getItemName())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .amount(request.getQuantity() * request.getPrice())
                .build();
    }

    public static AnnadaanItem updateEntity(AnnadaanItemRequestDTO request, AnnadaanItem item) {
        item.setItemName(request.getItemName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setAmount(request.getQuantity() * request.getPrice());
        return item;
    }

    public static AnnadaanBooking mapToBooking(AnnadaanBookingRequestDTO request,
                                               AnnadaanItemShortDTO item,
                                               AnnadaanItem annadaanItem,
                                               Txn txn) {
        return AnnadaanBooking.builder()
                .year(request.getYear())
                .flat(request.getFlat())
                .building(request.getBuilding())
                .bookingName(request.getBookingName())
                .quantity(item.getReqQuantity())
                .amount(item.getPrice()*item.getReqQuantity())
                .isConfirmed(false)
                .annadaanItem(annadaanItem)
                .txn(txn)
                .build();
    }
}
