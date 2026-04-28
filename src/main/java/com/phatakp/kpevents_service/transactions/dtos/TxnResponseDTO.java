package com.phatakp.kpevents_service.transactions.dtos;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleBookingDTO;
import com.phatakp.kpevents_service.transactions.models.TxnMode;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.users.dto.UserShortDTO;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TxnResponseDTO {
        private String id;
        private String description;
        private LocalDate date;
        private Float amount;
        private Short year;
        private LocalDateTime createdAt;

        @Enumerated(EnumType.STRING)
        private TxnMode txnMode;

        @Enumerated(EnumType.STRING)
        private TxnType txnType;

        @Enumerated(EnumType.STRING)
        private TxnSubType txnSubType;

        @Enumerated(EnumType.STRING)
        private Committee committee;

        private UserShortDTO txnUser;
        private UserShortDTO logUser;
        private DonationDTO donation;
        private String trfId;
        private List<AnnadaanBookingDTO> annadaanBookings = new ArrayList<>();
        private List<TempleBookingDTO> templeBookings = new ArrayList<>();
}
