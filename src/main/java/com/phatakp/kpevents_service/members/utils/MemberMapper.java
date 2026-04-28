package com.phatakp.kpevents_service.members.utils;

import com.phatakp.kpevents_service.members.dtos.MemberRequestDTO;
import com.phatakp.kpevents_service.members.dtos.MemberResponseDTO;
import com.phatakp.kpevents_service.members.models.CommitteeMember;
import com.phatakp.kpevents_service.users.utils.UserMapper;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {
    public static CommitteeMember mapToEntity(MemberRequestDTO request) {
        return CommitteeMember.builder()
                .committee(request.getCommittee())
                .isActive(false)
                .build();
    }

    public static MemberResponseDTO mapToResponseDTO(CommitteeMember member) {
        return MemberResponseDTO.builder()
                .id(member.getId())
                .committee(member.getCommittee())
                .isActive(member.getIsActive())
                .user(UserMapper.mapToShortDTO(member.getUser()))
                .build();
    }
}
