package com.nextstep.coreapi.interest.service.impl;

import com.nextstep.coreapi.interest.entity.Interest;
import com.nextstep.coreapi.interest.exception.UnknownInterestException;
import com.nextstep.coreapi.interest.repository.IInterestRepository;
import com.nextstep.coreapi.interest.service.IInterestService;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InterestServiceImpl implements IInterestService {

    private final IInterestRepository interestRepository;

    @Override
    public Set<Interest> getAllByIds(Set<Long> interestIds) {
        List<Interest> interests = interestRepository.findAllById(interestIds);
        if (interests.size() != interestIds.size()) {
            Set<Long> missingInterests = new HashSet<>(interestIds);
            for (Interest interest : interests) {
                missingInterests.remove(interest.getId());
            }
            throw new UnknownInterestException(missingInterests);
        }
        return new HashSet<>(interests);
    }
}
