package com.amit.AirBnb.service;

import com.amit.AirBnb.dto.ProfileUpdateRequestDto;
import com.amit.AirBnb.dto.UserDto;
import com.amit.AirBnb.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();

}
