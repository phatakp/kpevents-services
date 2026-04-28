package com.phatakp.kpevents_service.control;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ControlDTO {
    @NotNull(message = "Active Year is required")
    private Short activeYear;

    @NotNull(message = "Annadaan Active flag is required")
    private Boolean isAnnadaanActive;
}
