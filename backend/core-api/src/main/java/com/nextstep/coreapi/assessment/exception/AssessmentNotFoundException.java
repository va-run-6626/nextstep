package com.nextstep.coreapi.assessment.exception;

import com.nextstep.coreapi.common.exception.ApiException;
import com.nextstep.coreapi.common.exception.ErrorCode;

public class AssessmentNotFoundException extends ApiException {
    public AssessmentNotFoundException(Long id) {
        super(ErrorCode.ASSESSMENT_NOT_FOUND, "Assessment not found with id: " + id);
    }
}
