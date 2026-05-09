package com.x.user.mapper;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.x.user.dto.UserAddressDto;
import com.x.user.dto.UserInfoDto;
import com.x.user.entity.UserInfo;
import com.x.user.utility.UtilityFunction;

@Component
public class UserInfoMapper extends AbstractMapper<UserInfo, UserInfoDto> {

    public UserInfoMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper);
    }

    @Override
    public void configure() {
        PropertyMap<UserInfo, UserInfoDto> map = new PropertyMap<UserInfo, UserInfoDto>() {
            @Override
            protected void configure() {
                skip(destination.getUserAddresses()); // skip mapping the full object
            }
        };
        this.configuredModelMapper.addMappings(map);
    }

    @Override
    public UserInfoDto entityToDto(UserInfo entity) {
        UserInfoDto dto = this.configuredModelMapper.map(entity, UserInfoDto.class);

        var addressList = UtilityFunction.getStream(entity.getUserAddresses())
                .map(userAddress -> this.configuredModelMapper.map(userAddress, UserAddressDto.class))
                .collect(Collectors.toList());
        dto.setUserAddresses(addressList);

        return dto;
    }

    @Override
    public UserInfo dtoToEntity(UserInfoDto dto) {
        UserInfo entity = this.configuredModelMapper.map(dto, UserInfo.class);
        return entity;
    }

    @Override
    public UserInfoDto entityToDtoPartial(UserInfo entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDtoPartial'");
    }

    @Override
    public UserInfo dtoToEntityPartial(UserInfoDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }
}
