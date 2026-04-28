package com.phatakp.kpevents_service.users.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO extends FlatNumberDTO {
    @NotNull
    @NotBlank(message = "Clerk ID is required")
    private String clerkId;

    @NotNull
    @NotBlank(message = "Email is required")
    private String email;

    @NotNull
    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotNull
    @NotBlank(message = "Last Name is required")
    private String lastName;

    private String imageUrl;



}
