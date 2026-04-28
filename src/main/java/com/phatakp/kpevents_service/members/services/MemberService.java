package com.phatakp.kpevents_service.members.services;

import com.phatakp.kpevents_service.members.dtos.MemberRequestDTO;
import com.phatakp.kpevents_service.members.dtos.MemberResponseDTO;
import com.phatakp.kpevents_service.members.models.Committee;

import java.util.List;

public interface MemberService {
    MemberResponseDTO addMember(MemberRequestDTO request);

    List<MemberResponseDTO> getMembersForCommittee(Committee committee);

    List<MemberResponseDTO> getMembersPendingForActivation(String loggedInUserID);

    MemberResponseDTO isMember(String clerkId, Committee committee, Boolean throwError);

    void approveMember(Long memberId,String loggedInUserID);

    void deleteMember(Long memberId,String loggedInUserID);

    void assertIsOwner(String loggedInUserId, String clerkId, String action);
}
