package com.phatakp.kpevents_service.transactions.dtos.temple;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TempleBookingDTO {
    private String id;
    private String itemName;
    private String bookingName;
    private String flatNumber;
    private Float amount;
    private Boolean isConfirmed;
}
