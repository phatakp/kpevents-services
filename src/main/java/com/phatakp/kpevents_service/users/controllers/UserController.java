package com.phatakp.kpevents_service.users.controllers;

import com.phatakp.kpevents_service.users.dto.UserRequestDTO;
import com.phatakp.kpevents_service.users.dto.UserResponseDTO;
import com.phatakp.kpevents_service.users.models.User;
import com.phatakp.kpevents_service.users.services.UserService;
import com.phatakp.kpevents_service.users.utils.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Tag(name = "User Module")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


    @Operation(summary = "Create or update User Profile")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @PostMapping
    public ResponseEntity<UserResponseDTO> upsertUser(
            @Valid @RequestBody UserRequestDTO request
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        userService.assertIsOwner(authentication.getName(),
                request.getClerkId(),
                "create user profile");
        return ResponseEntity.ok(userService.upsertUser(request));
    }


    @Operation(summary = "Get User Profile By User ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = User.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Logged in User is not the owner of the record", content = @Content),
    })
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(
            @PathVariable @Parameter(description = "ID of the user to be retrieved",required = true) String userId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info("Get user by id :{} ",authentication.getName());
        assert authentication != null;
        userService.assertIsOwner(authentication.getName(), userId, "get user profile");
        return ResponseEntity.ok(userService.getUserByClerkId(userId));
    }


    @Operation(summary = "Get User Profile of current logged in user")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Logged in User is not the owner of the record", content = @Content),
    })
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getLoggedInUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        var user = userService.getUserByClerkId(authentication.getName());
        return ResponseEntity.ok(UserMapper.mapToResponseDTO(user));
    }

    @Operation(summary = "Check if logged in user is admin")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Logged in User is not the owner of the record", content = @Content),
    })
    @GetMapping("/is-admin")
    public ResponseEntity<Void> assertIsAdmin() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        userService.assertIsAdmin(authentication.getName(), "perform this operation");
        return ResponseEntity.ok().build();
    }
}
