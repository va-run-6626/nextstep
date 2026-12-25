package com.nextstep.coreapi.interest.repository;

import com.nextstep.coreapi.interest.entity.Interest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IInterestRepository extends JpaRepository<Interest, Long> {}
