package com.nextstep.coreapi.assessment;

import java.util.Set;

public record CreateAssessmentRequest(
        Integer weeklyHours, String targetRole, String otherSkills, Set<Long> skillIds, Set<Long> interestIds) {}
