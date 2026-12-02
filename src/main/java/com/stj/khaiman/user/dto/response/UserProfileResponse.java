package com.stj.khaiman.user.dto.response;

import java.time.LocalDate;

public record UserProfileResponse(
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate dob,
        String avatarUrl
) {
}
