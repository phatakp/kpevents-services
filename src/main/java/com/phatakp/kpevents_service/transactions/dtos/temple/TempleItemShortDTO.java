package com.phatakp.kpevents_service.transactions.dtos.temple;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TempleItemShortDTO {
    private Long id;
    private String itemName;
    private Float reqAmount;
    private Float bookedAmt;
}
