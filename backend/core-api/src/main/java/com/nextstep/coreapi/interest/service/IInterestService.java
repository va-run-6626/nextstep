package com.nextstep.coreapi.interest.service;

import com.nextstep.coreapi.interest.entity.Interest;
import java.util.Set;

public interface IInterestService {
    Set<Interest> getAllByIds(Set<Long> interestIds);
}
