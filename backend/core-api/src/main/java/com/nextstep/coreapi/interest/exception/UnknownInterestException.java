package com.nextstep.coreapi.interest.exception;

import com.nextstep.coreapi.common.exception.ApiException;
import com.nextstep.coreapi.common.exception.ErrorCode;
import java.util.Set;

public class UnknownInterestException extends ApiException {
    public UnknownInterestException(Set<Long> missingInterests) {
        super(ErrorCode.UNKNOWN_INTEREST, "Unknown interests with ids: " + missingInterests);
    }
}
