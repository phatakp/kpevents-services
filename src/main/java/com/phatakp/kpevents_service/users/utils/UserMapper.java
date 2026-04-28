package com.phatakp.kpevents_service.users.utils;

import com.phatakp.kpevents_service.users.dto.UserRequestDTO;
import com.phatakp.kpevents_service.users.dto.UserResponseDTO;
import com.phatakp.kpevents_service.users.dto.UserShortDTO;
import com.phatakp.kpevents_service.users.models.User;
import com.phatakp.kpevents_service.users.models.UserRole;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public static User updateUser(User user,
                                  UserRequestDTO request) {
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setBuilding(request.getBuilding());
        user.setFlat(request.getFlat());
        return user;
    }

    public static UserResponseDTO mapToResponseDTO(User user) {
        if (user==null) {
            return null;
        }

        return UserResponseDTO
                .builder()
                .clerkId(user.getClerkId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .imageUrl(user.getImageUrl())
                .flatNumber(user.getBuilding()+"-"+user.getFlat())
                .build();
    }

    public static User mapToEntity(UserRequestDTO user) {
        return User
                .builder()
                .clerkId(user.getClerkId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(UserRole.USER)
                .imageUrl(user.getImageUrl())
                .building(user.getBuilding())
                .flat(user.getFlat())
                .build();
    }

    public static UserShortDTO mapToShortDTO(User user) {
        return UserShortDTO.builder()
                .clerkId(user.getClerkId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .imageUrl(user.getImageUrl())
                .flatNumber(user.getBuilding()+"-"+user.getFlat())
                .build();
    }
}
