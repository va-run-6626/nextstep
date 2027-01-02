package com.nextstep.coreapi.assessment.repository;

import com.nextstep.coreapi.assessment.entity.Assessment;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAssessmentRepository extends JpaRepository<Assessment, Long> {
    Optional<Assessment> findByIdAndOwnerId(Long id, String ownerId);
}
