package com.phatakp.kpevents_service.transactions.dtos;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.models.TxnMode;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.users.models.Building;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TxnRequestDTO  {

    @NotNull(message = "Year is required")
    private Short year;

    @NotNull(message = "Txn User is required")
    private String fromUserId;

    @NotNull(message = "Date is required")
    private LocalDate date;

    private String toUserId;
    private Short quantity;

    @NotNull(message = "Amount is required")
    private Float amount;

    @NotNull(message = "Committee is required")
    @Enumerated(EnumType.STRING)
    private Committee committee;

    @NotNull(message = "Txn Type is required")
    @Enumerated(EnumType.STRING)
    private TxnType txnType;

    @Enumerated(EnumType.STRING)
    private TxnSubType txnSubType;

    @NotNull(message = "Txn Mode is required")
    @Enumerated(EnumType.STRING)
    private TxnMode txnMode;

    private String description;
    private String donorName;

    @Enumerated(EnumType.STRING)
    private Building building;
    private Short flat;

}
