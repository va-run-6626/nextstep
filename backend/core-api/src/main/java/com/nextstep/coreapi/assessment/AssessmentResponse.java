package com.nextstep.coreapi.assessment;

import com.nextstep.coreapi.interest.InterestResponse;
import com.nextstep.coreapi.skill.SkillResponse;
import java.time.Instant;
import java.util.Set;

public record AssessmentResponse(
        Long id,
        Integer weeklyHours,
        String targetRole,
        String otherSkills,
        Instant createdAt,
        Set<SkillResponse> skills,
        Set<InterestResponse> interests) {}
