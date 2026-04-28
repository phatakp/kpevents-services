package com.phatakp.kpevents_service.users.services;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.users.dto.UserRequestDTO;
import com.phatakp.kpevents_service.users.dto.UserResponseDTO;
import com.phatakp.kpevents_service.users.models.User;
import com.phatakp.kpevents_service.users.models.UserRole;
import com.phatakp.kpevents_service.users.repositories.UserRepository;
import com.phatakp.kpevents_service.users.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements  UserService{

    private final UserRepository userRepository;

    /**
     * @param request details to create / update user profile
     * @return UserResponse
     */
    @Override
    public UserResponseDTO upsertUser(UserRequestDTO request) {
        var user = userRepository.findByClerkId(request.getClerkId());
        if (user.isPresent()) {
            User existingUser = user.get();
            var updatedUser = UserMapper.updateUser(existingUser, request);
            var savedUser =  userRepository.save(updatedUser);
            return UserMapper.mapToResponseDTO(savedUser);
        }

        User newUser = UserMapper.mapToEntity(request);
        var savedUser =  userRepository.save(newUser);
        return UserMapper.mapToResponseDTO(savedUser);
    }



    /**
     * @param clerkId ClerkID of user
     * @return UserEntity
     */
    @Override
    public User getUserByClerkId(String clerkId) {
        return userRepository.findByClerkId(clerkId).orElseThrow(()->
                new APIException("User not found with clerkId: " + clerkId, HttpStatus.NOT_FOUND)
                );
    }



    /**
     * @param loggedInUserId ClerkID of logged in user
     * @param clerkId ClerkID to check
     * @param action Action being requested
     */
    @Override
    public void assertIsOwner(String loggedInUserId, String clerkId, String action) {
        if (!loggedInUserId.equals(clerkId)) {
            throw new APIException("You are not allowed to " + action, HttpStatus.UNAUTHORIZED);
        }
    }



    /**
     * @param loggedInUserId ClerkID of logged in user
     * @param action Action being requested
     */
    @Override
    public void assertIsAdmin(String loggedInUserId, String action) {
        if (!userRepository.existsByClerkIdAndRole(loggedInUserId, UserRole.ADMIN)){
            throw new APIException("Only admin is allowed to " + action, HttpStatus.UNAUTHORIZED);
        }
    }
}
