package com.nextstep.coreapi.skill.service;

import com.nextstep.coreapi.skill.entity.Skill;
import java.util.Set;

public interface ISkillService {
    Set<Skill> getAllByIds(Set<Long> skillIds);
}
