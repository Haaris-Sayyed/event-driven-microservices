package com.example.profile.query.handler;

import com.example.profile.dto.ProfileDto;
import com.example.profile.query.FindProfileQuery;
import com.example.profile.service.IProfileService;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProfileQueryHandler {

    private final IProfileService iProfileService;

    @QueryHandler
    public ProfileDto findCustomer(FindProfileQuery findProfileQuery){
        return iProfileService.fetchProfile(findProfileQuery.getMobileNumber());
    }
}
