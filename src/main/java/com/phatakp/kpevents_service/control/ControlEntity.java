package com.phatakp.kpevents_service.control;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "control")
public class ControlEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private String id;

    private Short activeYear;

    @NotNull
    private Boolean isAnnadaanActive;
}
