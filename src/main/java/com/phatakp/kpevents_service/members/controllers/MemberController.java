package com.phatakp.kpevents_service.members.controllers;

import com.phatakp.kpevents_service.members.dtos.MemberRequestDTO;
import com.phatakp.kpevents_service.members.dtos.MemberResponseDTO;
import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.members.services.MemberService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@Tag(name="Member Module")
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @Operation(summary = "Add new member to committee")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not authorized for operation", content = @Content),
    })
    @PostMapping
    public ResponseEntity<MemberResponseDTO> createMember(
            @Valid @RequestBody MemberRequestDTO request
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        memberService.assertIsOwner(authentication.getName(), request.getUserId(),"add committee member");
        return ResponseEntity.ok(memberService.addMember(request));
    }



    @Operation(summary = "Get all members of a committee")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/{committee}")
    public ResponseEntity<List<MemberResponseDTO>> getMembers(
            @Parameter(description = "Committee Name",required = true)
            @PathVariable Committee committee
    ) {
        return ResponseEntity.ok(memberService.getMembersForCommittee(committee));
    }



    @Operation(summary = "Get all members pending for activation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not authorized for operation", content = @Content),
    })
    @GetMapping("/pending")
    public ResponseEntity<List<MemberResponseDTO>> getPendingMembers() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(memberService.getMembersPendingForActivation(authentication.getName()));
    }


    @Operation(summary = "Check if user is active member of a committee")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/check/{committee}/{userId}/{throwErr}")
    public ResponseEntity<MemberResponseDTO> isCommitteeMember(
            @Parameter(description = "Committee Name",required = true)
            @PathVariable Committee committee,
            @Parameter(description = "User Id")
            @PathVariable Optional<String> userId,
            @Parameter(description = "Whether error or null is required")
            @PathVariable Optional<Boolean> throwErr
            ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        var clerkId = userId.orElse(authentication.getName());
        return ResponseEntity.ok(memberService.isMember(clerkId, committee, throwErr.orElse(false)));
    }


    @Operation(summary = "Approve a request to become member of a committee")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "404", description = "Member Not Found", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not authorized for operation", content = @Content),
    })
    @PutMapping("/approve/{memberId}")
    public ResponseEntity<Void> approveMember(
            @PathVariable Long memberId
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        memberService.approveMember(memberId, authentication.getName());
        return ResponseEntity.status(HttpStatus.OK).build();
    }



    @Operation(summary = "Delete a pending request to become member of a committee")
    @ApiResponses({
            @ApiResponse(responseCode = "204", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "404", description = "Member Not Found", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not authorized for operation", content = @Content),
    })
    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMember(
            @PathVariable Long memberId
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        memberService.deleteMember(memberId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
