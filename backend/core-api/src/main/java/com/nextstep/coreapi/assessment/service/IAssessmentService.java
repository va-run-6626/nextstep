package com.nextstep.coreapi.assessment.service;

import com.nextstep.coreapi.assessment.dto.AssessmentResponse;
import com.nextstep.coreapi.assessment.dto.CreateAssessmentRequest;

public interface IAssessmentService {
    AssessmentResponse create(CreateAssessmentRequest assessmentRequest, String ownerId);

    AssessmentResponse getByIdAndOwnerId(Long id, String ownerId);
}
