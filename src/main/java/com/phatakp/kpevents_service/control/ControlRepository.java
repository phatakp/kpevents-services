package com.phatakp.kpevents_service.control;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ControlRepository extends JpaRepository<ControlEntity, String> {
    Optional<ControlEntity> findFirstByActiveYear(Short year);
}
