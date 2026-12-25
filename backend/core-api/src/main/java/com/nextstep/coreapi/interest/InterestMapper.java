package com.nextstep.coreapi.interest;

import org.springframework.stereotype.Component;

@Component
public class InterestMapper {
    public InterestResponse toResponse(Interest interest) {
        return new InterestResponse(interest.getId(), interest.getInterestName());
    }
}
