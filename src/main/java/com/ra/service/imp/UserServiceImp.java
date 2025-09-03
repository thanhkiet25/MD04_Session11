package com.ra.service.imp;

import com.ra.dto.UserDtoLogin;
import com.ra.dto.UserDtoRegister;
import com.ra.model.User;
import com.ra.model.UserLogin;
import com.ra.repository.UserRepository;
import com.ra.service.UploadService;
import com.ra.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UploadService uploadService;
    @Override
    public User register(UserDtoRegister userDtoRegister) {
        User user = User.builder()
                .email(userDtoRegister.getEmail())
                .userName(userDtoRegister.getUserName())
                .passWord(userDtoRegister.getPassWord())
                .build();
        if(userDtoRegister.getAvatar() != null && !userDtoRegister.getAvatar().isEmpty()) {
            String urlAvatar = uploadService.upload(userDtoRegister.getAvatar());
            user.setAvatarUrl(urlAvatar);
        }
        return userRepository.register(user);
    }

    @Override
    public User login(UserDtoLogin userDtoLogin) {
       User user = userRepository.login(userDtoLogin.getUserName(),  userDtoLogin.getPassWord());
       if(user != null) {
           UserLogin.user=user;
       }
       return user;
    }
}
