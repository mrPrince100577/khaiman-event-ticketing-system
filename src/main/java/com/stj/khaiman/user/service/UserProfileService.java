package com.stj.khaiman.user.service;

import com.stj.khaiman.user.dto.request.UserProfileRequest;
import com.stj.khaiman.user.dto.response.UserProfileResponse;

public interface UserProfileService {
    /*Upsert User Profile method
            Create when User doesn't have profile
            Update when User has profile and want to change profile information*/
    UserProfileResponse modifyUserProfile(Long userId, UserProfileRequest request);

    UserProfileResponse getProfile(Long userId);
}
