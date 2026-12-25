package com.nextstep.coreapi.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    ASSESSMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "Assessment not found"),
    UNKNOWN_SKILL(HttpStatus.BAD_REQUEST, "Unknown skill"),
    UNKNOWN_INTEREST(HttpStatus.BAD_REQUEST, "Unknown interest"),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "Validation failed");
    private final HttpStatus httpStatus;
    private final String title;
}
