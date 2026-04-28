package com.phatakp.kpevents_service.transactions.dtos.temple;

import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.users.dto.FlatNumberDTO;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TempleBookingRequestDTO extends FlatNumberDTO {
    @NotNull(message = "Booking Name is required")
    private String bookingName;

    @NotNull(message = "Receiver is required")
    private String userId;

    @NotNull(message = "Amount is required")
    private Float totAmount;

    private List<TempleItemShortDTO> items;
}
