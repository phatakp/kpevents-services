package com.phatakp.kpevents_service.users.repositories;

import com.phatakp.kpevents_service.users.models.User;
import com.phatakp.kpevents_service.users.models.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByClerkIdAndRole(String clerkId, UserRole role);

    Optional<User> findByClerkId(String clerkId);
}
