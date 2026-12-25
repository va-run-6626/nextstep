package com.nextstep.coreapi.assessment.dto;

import com.nextstep.coreapi.interest.dto.InterestResponse;
import com.nextstep.coreapi.skill.dto.SkillResponse;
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
