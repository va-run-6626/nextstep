package com.nextstep.coreapi.assessment.entity;

import com.nextstep.coreapi.interest.entity.Interest;
import com.nextstep.coreapi.skill.entity.Skill;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "assessments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Assessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer weeklyHours;
    private String targetRole;
    private String otherSkills;
    private Instant createdAt;
    private String ownerId;

    @ManyToMany
    @JoinTable(
            name = "assessment_skills",
            joinColumns = @JoinColumn(name = "assessment_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id"))
    private Set<Skill> skills = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "assessment_interests",
            joinColumns = @JoinColumn(name = "assessment_id"),
            inverseJoinColumns = @JoinColumn(name = "interest_id"))
    private Set<Interest> interests = new HashSet<>();

    @Builder
    private Assessment(
            Integer weeklyHours,
            String targetRole,
            String otherSkills,
            Set<Skill> skills,
            Set<Interest> interests,
            String ownerId) {
        this.weeklyHours = weeklyHours;
        this.targetRole = targetRole;
        this.otherSkills = otherSkills;
        this.skills = skills;
        this.interests = interests;
        this.createdAt = Instant.now().truncatedTo(ChronoUnit.MICROS);
        this.ownerId = ownerId;
    }
}
