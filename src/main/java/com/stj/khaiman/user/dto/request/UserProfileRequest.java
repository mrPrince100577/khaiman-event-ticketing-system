package com.stj.khaiman.user.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UserProfileRequest(

        @NotBlank(message = "First Name must not be blank!")
        @Size(min = 1, max = 50, message = "First Name must from 1-50 characters")
        String firstName,

        @NotBlank(message = "Last Name must not be blank!")
        @Size(min = 1, max = 50, message = "Last Name must from 1-50 characters")
        String lastName,

        @Pattern(
                regexp = "^(03|05|07|08|09)[0-9]{8}$",
                message = "Wrong Vietnamese's phone number format"
        )
        @NotBlank(message = "Phone Number must not be blank")
        String phoneNumber,

        @Past(message = "Date of birth invalid")
        @NotNull(message = "Date of birth must not be blank")
        LocalDate dob,

        @Size(max = 255, message = "Avatar Url can not exceed 255 characters")
        String avatarUrl
) {

}
