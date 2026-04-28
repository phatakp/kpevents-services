package com.phatakp.kpevents_service.users.services;

import com.phatakp.kpevents_service.users.dto.UserRequestDTO;
import com.phatakp.kpevents_service.users.dto.UserResponseDTO;
import com.phatakp.kpevents_service.users.models.User;

public interface UserService {
    UserResponseDTO upsertUser(UserRequestDTO userRequestDTO);

    User getUserByClerkId(String clerkId);

    void assertIsOwner(String loggedInUserId, String clerkId, String action);

    void assertIsAdmin(String loggedInUserId, String action);
}
