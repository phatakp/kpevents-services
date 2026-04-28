package com.phatakp.kpevents_service.transactions.dtos.temple;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TempleItemRequestDTO {
    @NotNull(message = "Item Name is required")
    private String itemName;

    @NotNull(message = "Amount is required")
    private Float amount;
}
