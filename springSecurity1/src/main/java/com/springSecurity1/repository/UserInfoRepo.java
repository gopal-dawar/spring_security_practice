package com.springSecurity1.repository;

import com.springSecurity1.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserInfoRepo extends JpaRepository<UserInfo, Long> {
    UserInfo findByUsername(String username);
}
