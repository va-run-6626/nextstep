package com.nextstep.coreapi.assessment.mapper;

import com.nextstep.coreapi.assessment.dto.AssessmentResponse;
import com.nextstep.coreapi.assessment.dto.CreateAssessmentRequest;
import com.nextstep.coreapi.assessment.entity.Assessment;
import com.nextstep.coreapi.interest.entity.Interest;
import com.nextstep.coreapi.interest.mapper.InterestMapper;
import com.nextstep.coreapi.skill.entity.Skill;
import com.nextstep.coreapi.skill.mapper.SkillMapper;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssessmentMapper {

    private final SkillMapper skillMapper;
    private final InterestMapper interestMapper;

    public AssessmentResponse toResponse(Assessment assessment) {
        return new AssessmentResponse(
                assessment.getId(),
                assessment.getWeeklyHours(),
                assessment.getTargetRole(),
                assessment.getOtherSkills(),
                assessment.getCreatedAt(),
                assessment.getSkills().stream().map(skillMapper::toResponse).collect(Collectors.toSet()),
                assessment.getInterests().stream()
                        .map(interestMapper::toResponse)
                        .collect(Collectors.toSet()));
    }

    public Assessment toEntity(
            CreateAssessmentRequest assessmentRequest, Set<Skill> skills, Set<Interest> interests, String ownerId) {
        return Assessment.builder()
                .weeklyHours(assessmentRequest.weeklyHours())
                .targetRole(assessmentRequest.targetRole())
                .otherSkills(assessmentRequest.otherSkills())
                .ownerId(ownerId)
                .skills(skills)
                .interests(interests)
                .build();
    }
}
