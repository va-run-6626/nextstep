package com.nextstep.coreapi.assessment.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record CreateAssessmentRequest(
        @Min(1) @Max(60) @NotNull Integer weeklyHours,
        @Size(max = 200) String targetRole,
        @Size(max = 200) String otherSkills,
        @NotEmpty Set<Long> skillIds,
        @NotEmpty Set<Long> interestIds) {}
