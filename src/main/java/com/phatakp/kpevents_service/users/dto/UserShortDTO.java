package com.phatakp.kpevents_service.users.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserShortDTO {
    private String clerkId;
    private String firstName;
    private String lastName;
    private String imageUrl;
    private String flatNumber;
}
