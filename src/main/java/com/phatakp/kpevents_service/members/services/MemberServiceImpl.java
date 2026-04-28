package com.phatakp.kpevents_service.members.services;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.members.dtos.MemberRequestDTO;
import com.phatakp.kpevents_service.members.dtos.MemberResponseDTO;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.repositories.MemberRepository;
import com.phatakp.kpevents_service.members.utils.MemberMapper;
import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;
    private final UserService userService;

    /**
     * @param request details to add committee member
     * @return MemberResponse
     */
    @Override
    public MemberResponseDTO addMember(MemberRequestDTO request) {
        var user = userService.getUserByClerkId(request.getUserId());
        var member = MemberMapper.mapToEntity(request);
        member.setUser(user);
        var savedMember = memberRepository.save(member);
        return MemberMapper.mapToResponseDTO(savedMember);
    }

    /**
     * @param committee Name of committee
     * @return List of Members
     */
    @Override
    public List<MemberResponseDTO> getMembersForCommittee(Committee committee) {
        return memberRepository.getCommitteeMembersByCommittee(committee)
                .stream()
                .map(MemberMapper::mapToResponseDTO)
                .toList();
    }

    /**
     * @return List of members
     */
    @Override
    public List<MemberResponseDTO> getMembersPendingForActivation(String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"get pending members");
        return memberRepository.getCommitteeMembersByIsActive()
                .stream()
                .map(MemberMapper::mapToResponseDTO)
                .toList();
    }

    /**
     * @param clerkId   ClerkId of user that needs to be checked
     * @param committee Committee name for which member to be checked
     * @param throwError Flag to show if error should be thrown
     * @return CommitteeMember
     */
    @Override
    public MemberResponseDTO isMember(String clerkId, Committee committee, Boolean throwError) {
        var member = memberRepository.findCommitteeMemberByUserAndCommittee(clerkId, committee)
                .orElse(null);
        if (member == null) {
            if (throwError) {
                throw new APIException("Only active committee members can see details", HttpStatus.UNAUTHORIZED);
            }
            return null;
        } else {
            if (throwError && !member.getIsActive()) {
                throw new APIException("Only active committee members can see details",HttpStatus.UNAUTHORIZED);
            }
            return MemberMapper.mapToResponseDTO(member);
        }
    }

    /**
     * @param memberId CommitteeMember id to be approved
     */
    @Override
    public void approveMember(Long memberId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"approve member");
        var member = memberRepository.findById(memberId).orElseThrow(()->
                new APIException("Member not found with id: "+ memberId,HttpStatus.NOT_FOUND));
        member.setIsActive(true);
        memberRepository.save(member);
    }

    /**
     * @param memberId CommitteeMember id to be deleted
     */
    @Override
    public void deleteMember(Long memberId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"delete member");
        var member = memberRepository.findById(memberId).orElseThrow(()->
                new APIException("Member not found with id: "+ memberId,HttpStatus.NOT_FOUND));

        memberRepository.delete(member);
    }

    /**
     * @param loggedInUserId ClerkId of logged in user
     * @param clerkId        ClerkId to check
     * @param action         Action requested
     */
    @Override
    public void assertIsOwner(String loggedInUserId, String clerkId, String action) {
        if (!loggedInUserId.equals(clerkId)) {
            throw new APIException("You are not authorized to " + action, HttpStatus.UNAUTHORIZED);
        }
    }
}
