package com.ra.service;

import com.ra.dto.UserDtoLogin;
import com.ra.dto.UserDtoRegister;
import com.ra.model.User;

public interface UserService {
    User register(UserDtoRegister userDtoRegister);

    User login(UserDtoLogin userDtoLogin);
}
