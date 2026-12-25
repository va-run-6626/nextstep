package com.nextstep.coreapi.assessment;

import org.springframework.data.jpa.repository.JpaRepository;

interface IAssessmentRepository extends JpaRepository<Assessment, Long> {}
