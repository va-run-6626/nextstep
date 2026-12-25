package com.nextstep.coreapi.skill.mapper;

import com.nextstep.coreapi.skill.dto.SkillResponse;
import com.nextstep.coreapi.skill.entity.Skill;
import org.springframework.stereotype.Component;

@Component
public class SkillMapper {
    public SkillResponse toResponse(Skill skill) {
        return new SkillResponse(skill.getId(), skill.getSkillName());
    }
}
