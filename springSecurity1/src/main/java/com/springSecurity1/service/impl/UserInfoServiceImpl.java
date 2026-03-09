package com.springSecurity1.service.impl;

import com.springSecurity1.entity.UserInfo;
import com.springSecurity1.repository.UserInfoRepo;
import com.springSecurity1.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserInfoServiceImpl implements UserInfoService {

    @Autowired
    private UserInfoRepo userInfoRepo;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserInfo register(UserInfo userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        userInfo.setRole("USER");
        return userInfoRepo.save(userInfo);
    }

}
