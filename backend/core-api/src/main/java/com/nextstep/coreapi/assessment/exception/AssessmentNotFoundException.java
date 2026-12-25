package com.nextstep.coreapi.assessment.exception;

public class AssessmentNotFoundException extends RuntimeException {
    public AssessmentNotFoundException() {
        super();
    }

    public AssessmentNotFoundException(String message) {
        super(message);
    }
}
