package com.nextstep.coreapi.skill.service.impl;

import com.nextstep.coreapi.skill.entity.Skill;
import com.nextstep.coreapi.skill.exception.UnknownSkillException;
import com.nextstep.coreapi.skill.repository.ISkillRepository;
import com.nextstep.coreapi.skill.service.ISkillService;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements ISkillService {
    private final ISkillRepository skillRepository;

    @Override
    public Set<Skill> getAllByIds(Set<Long> skillIds) {
        List<Skill> skills = skillRepository.findAllById(skillIds);
        if (skills.size() != skillIds.size()) {
            Set<Long> missingSkills = new HashSet<>(skillIds);
            for (Skill skill : skills) {
                missingSkills.remove(skill.getId());
            }
            throw new UnknownSkillException(missingSkills);
        }
        return new HashSet<>(skills);
    }
}
