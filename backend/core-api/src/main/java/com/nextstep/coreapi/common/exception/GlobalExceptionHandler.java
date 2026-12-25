package com.nextstep.coreapi.common.exception;

import java.time.Instant;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ProblemDetail handleApiException(ApiException exception) {
        ErrorCode errorCode = exception.getErrorCode();
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(errorCode.getHttpStatus(), exception.getMessage());
        problem.setTitle(errorCode.getTitle());
        problem.setProperty("code", errorCode.name());
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}
