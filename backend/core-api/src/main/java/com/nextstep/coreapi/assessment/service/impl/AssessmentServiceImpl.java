package com.nextstep.coreapi.assessment.service.impl;

import com.nextstep.coreapi.assessment.dto.AssessmentResponse;
import com.nextstep.coreapi.assessment.dto.CreateAssessmentRequest;
import com.nextstep.coreapi.assessment.entity.Assessment;
import com.nextstep.coreapi.assessment.exception.AssessmentNotFoundException;
import com.nextstep.coreapi.assessment.mapper.AssessmentMapper;
import com.nextstep.coreapi.assessment.repository.IAssessmentRepository;
import com.nextstep.coreapi.assessment.service.IAssessmentService;
import com.nextstep.coreapi.interest.entity.Interest;
import com.nextstep.coreapi.interest.service.IInterestService;
import com.nextstep.coreapi.skill.entity.Skill;
import com.nextstep.coreapi.skill.service.ISkillService;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AssessmentServiceImpl implements IAssessmentService {

    private final ISkillService skillService;
    private final IInterestService interestService;
    private final AssessmentMapper assessmentMapper;
    private final IAssessmentRepository assessmentRepository;

    @Override
    @Transactional
    public AssessmentResponse create(CreateAssessmentRequest assessmentRequest) {
        Set<Skill> skills = skillService.getAllByIds(assessmentRequest.skillIds());
        Set<Interest> interests = interestService.getAllByIds(assessmentRequest.interestIds());
        Assessment assessment = assessmentMapper.toEntity(assessmentRequest, skills, interests);
        assessment = assessmentRepository.save(assessment);
        return assessmentMapper.toResponse(assessment);
    }

    @Override
    @Transactional(readOnly = true)
    public AssessmentResponse getById(Long id) {
        Assessment assessment = assessmentRepository
                .findById(id)
                .orElseThrow(() -> new AssessmentNotFoundException("Assessment not found with id : " + id));
        return assessmentMapper.toResponse(assessment);
    }
}
