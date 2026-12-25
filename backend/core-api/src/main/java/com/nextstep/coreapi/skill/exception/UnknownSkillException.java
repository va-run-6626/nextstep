package com.nextstep.coreapi.skill.exception;

import com.nextstep.coreapi.common.exception.ApiException;
import com.nextstep.coreapi.common.exception.ErrorCode;
import java.util.Set;

public class UnknownSkillException extends ApiException {
    public UnknownSkillException(Set<Long> missingSkills) {
        super(ErrorCode.UNKNOWN_SKILL, "Unknown Skills with ids: " + missingSkills);
    }
}
