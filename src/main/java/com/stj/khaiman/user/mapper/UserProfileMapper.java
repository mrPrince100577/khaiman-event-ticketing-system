package com.stj.khaiman.user.mapper;

import com.stj.khaiman.user.dto.request.UserProfileRequest;
import com.stj.khaiman.user.dto.response.UserProfileResponse;
import com.stj.khaiman.user.entity.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    UserProfile toUserProfileEntity(UserProfileRequest request);

    UserProfileResponse toUserProfileResponse(UserProfile entity);

    void updateUserProfile(UserProfileRequest request, @MappingTarget UserProfile entity);
}
