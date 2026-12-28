package com.nextstep.coreapi.common.exception;

import java.time.Instant;
import java.util.List;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException exception) {
        ErrorCode errorCode = ErrorCode.VALIDATION_FAILED;
        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(errorCode.getHttpStatus(), "One or more fields are invalid");
        problem.setTitle(errorCode.getTitle());
        problem.setProperty("code", errorCode.name());
        problem.setProperty("timestamp", Instant.now());
        List<FieldValidationError> errors = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> new FieldValidationError(error.getField(), error.getDefaultMessage()))
                .toList();
        problem.setProperty("errors", errors);
        return problem;
    }
}
