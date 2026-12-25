package com.nextstep.coreapi.skill;

import org.springframework.stereotype.Component;

@Component
public class SkillMapper {
    public SkillResponse toResponse(Skill skill) {
        return new SkillResponse(skill.getId(), skill.getSkillName());
    }
}
