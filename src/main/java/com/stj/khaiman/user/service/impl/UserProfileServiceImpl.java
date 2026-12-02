package com.stj.khaiman.user.service.impl;

import com.stj.khaiman.common.exception.AppException;
import com.stj.khaiman.user.dto.request.UserProfileRequest;
import com.stj.khaiman.user.dto.response.UserProfileResponse;
import com.stj.khaiman.user.entity.UserEntity;
import com.stj.khaiman.user.entity.UserProfile;
import com.stj.khaiman.user.enums.UserStatus;
import com.stj.khaiman.user.exception.UserErrorCode;
import com.stj.khaiman.user.mapper.UserProfileMapper;
import com.stj.khaiman.user.repository.UserProfileRepository;
import com.stj.khaiman.user.repository.UserRepository;
import com.stj.khaiman.user.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserProfileMapper userProfileMapper;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserProfileResponse modifyUserProfile(Long userId, UserProfileRequest request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(UserErrorCode.USER_NOT_FOUND));
        UserProfile profile = userProfileRepository.findByUserId(userId);

        if (profile == null) {
            profile = userProfileMapper.toUserProfileEntity(request);
            profile.setUser(user);
            userProfileRepository.save(profile);
        } else {
            userProfileMapper.updateUserProfile(request, profile);
        }
        if (user.getUserStatus() == UserStatus.INACTIVE) {
            user.setUserStatus(UserStatus.ACTIVE);
        }
        return userProfileMapper.toUserProfileResponse(profile);

    }

    @Override
    public UserProfileResponse getProfile(Long userId) {
        UserProfile profile = userProfileRepository.findByUserId(userId);

        return userProfileMapper.toUserProfileResponse(profile);
    }
}
