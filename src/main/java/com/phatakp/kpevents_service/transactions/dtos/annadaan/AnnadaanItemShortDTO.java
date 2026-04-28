package com.phatakp.kpevents_service.transactions.dtos.annadaan;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnnadaanItemShortDTO {
    private Long id;
    private String itemName;
    private Float price;
    private Float reqQuantity;
    private Float bookedQty;
}
