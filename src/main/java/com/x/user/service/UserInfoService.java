package com.x.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.x.user.dto.UserInfoDto;
import com.x.user.entity.UserInfo;
import com.x.user.mapper.UserInfoMapper;
import com.x.user.repository.UserInfoRepository;
import com.x.user.utility.UtilityFunction;

@Service
public class UserInfoService {
    private UserInfoRepository repository;
    private UserInfoMapper mapper;
    public UserInfoService(UserInfoRepository repository, UserInfoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public long countUser() {
        return this.repository.count();
    }

    public UserInfoDto saveUserInfo(UserInfoDto userInfodDto) {
        UserInfo entity = this.mapper.dtoToEntity(userInfodDto);

        UtilityFunction.getStream(entity.getUserAddresses()).forEach(address -> {
            address.setUserInfo(entity);
        });

        UserInfo savedEntity = this.repository.save(entity);
        return this.mapper.entityToDto(savedEntity);
    }

    public List<UserInfoDto> listUser() {
        List<UserInfo> userInfos = this.repository.findAll();
        return this.mapper.entityListToDtoList(userInfos);
    }
}
