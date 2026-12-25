package com.nextstep.coreapi.skill.repository;

import com.nextstep.coreapi.skill.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISkillRepository extends JpaRepository<Skill, Long> {}
