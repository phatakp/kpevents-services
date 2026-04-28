package com.phatakp.kpevents_service.transactions.dtos.annadaan;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnnadaanItemRequestDTO {
    @NotNull(message = "Item Name is required")
    private String itemName;

    @NotNull(message = "Price is required")
    private Float price;

    @NotNull(message = "Quantity is required")
    private Float quantity;
}
