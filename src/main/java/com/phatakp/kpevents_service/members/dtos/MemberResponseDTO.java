package com.phatakp.kpevents_service.members.dtos;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.users.dto.UserShortDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MemberResponseDTO {
    private Long id;
    private Committee committee;
    private Boolean isActive;
    private UserShortDTO user;
}
