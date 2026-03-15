package com.x.user.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.x.user.entity.UserInfo;

public interface UserInfoRepository extends JpaRepository<UserInfo, UUID> {

}
