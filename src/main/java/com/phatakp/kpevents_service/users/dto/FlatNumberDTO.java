package com.phatakp.kpevents_service.users.dto;

import com.phatakp.kpevents_service.users.models.Building;
import com.phatakp.kpevents_service.validators.FlatNumber;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@FlatNumber
public class FlatNumberDTO {

    @NotNull(message = "Building is required")
    @Enumerated(EnumType.STRING)
    private Building building;

    @NotNull(message = "Flat is required")
    private Short flat;
}
