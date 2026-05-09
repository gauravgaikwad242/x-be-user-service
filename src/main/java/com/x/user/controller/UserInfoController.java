package com.x.user.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.x.user.dto.UserInfoDto;
import com.x.user.entity.UserInfo;
import com.x.user.service.UserInfoService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController()
@RequestMapping("user")
public class UserInfoController {
    private UserInfoService service;
    public UserInfoController(UserInfoService service) {
        this.service = service;
    }

    @GetMapping(value = "count")
    public Long getUserCount() {
        return this.service.countUser();
    }

    @PostMapping(value = "create")
    public UserInfoDto saveUserInfo(@RequestBody(required = true) UserInfoDto userInfoDto) {
        return this.service.saveUserInfo(userInfoDto);
    }

    @GetMapping(value = "list")
    public List<UserInfoDto> listUser() {
        return this.service.listUser();
    }
}
