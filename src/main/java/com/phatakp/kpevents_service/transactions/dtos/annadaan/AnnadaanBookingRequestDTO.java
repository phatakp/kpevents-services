package com.phatakp.kpevents_service.transactions.dtos.annadaan;

import com.phatakp.kpevents_service.users.dto.FlatNumberDTO;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnnadaanBookingRequestDTO extends FlatNumberDTO {
    @NotNull(message = "Booking Name is required")
    private String bookingName;

    @NotNull(message = "Year is required")
    private Short year;

    @NotNull(message = "Receiver is required")
    private String userId;

    @NotNull(message = "Amount is required")
    private Float totAmount;

    private List<AnnadaanItemShortDTO> items;
}
