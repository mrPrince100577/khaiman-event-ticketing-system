package com.stj.khaiman.user.controller;

import com.stj.khaiman.common.dto.response.ApiResponse;
import com.stj.khaiman.user.dto.request.UserProfileRequest;
import com.stj.khaiman.user.dto.response.UserProfileResponse;
import com.stj.khaiman.user.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users/me/profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @PutMapping()
    public ResponseEntity<ApiResponse<UserProfileResponse>> modifyUserProfile(@AuthenticationPrincipal Jwt jwt, @RequestBody @Valid UserProfileRequest request){
        Long userId = Long.parseLong(jwt.getSubject());

        UserProfileResponse response = userProfileService.modifyUserProfile(userId, request);

        return ResponseEntity.ok(ApiResponse.success("Create/Update Profile Success", response));
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<UserProfileResponse>> getProfile(@AuthenticationPrincipal Jwt jwt){
        Long userId = Long.parseLong(jwt.getSubject());

        UserProfileResponse response = userProfileService.getProfile(userId);

        return ResponseEntity.ok(ApiResponse.success("Get Profile Success", response));
    }
}
