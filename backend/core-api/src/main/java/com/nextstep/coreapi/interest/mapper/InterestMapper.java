package com.nextstep.coreapi.interest.mapper;

import com.nextstep.coreapi.interest.dto.InterestResponse;
import com.nextstep.coreapi.interest.entity.Interest;
import org.springframework.stereotype.Component;

@Component
public class InterestMapper {
    public InterestResponse toResponse(Interest interest) {
        return new InterestResponse(interest.getId(), interest.getInterestName());
    }
}
