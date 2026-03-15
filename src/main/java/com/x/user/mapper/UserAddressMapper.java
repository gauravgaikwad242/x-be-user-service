package com.x.user.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.x.user.dto.UserAddressDto;
import com.x.user.entity.UserAddress;

@Component
public class UserAddressMapper extends AbstractMapper<UserAddress, UserAddressDto>{

    public UserAddressMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper);
    } 

    @Override
    public void configure() {
        PropertyMap<UserAddress, UserAddressDto> map = new PropertyMap<UserAddress, UserAddressDto>() {
            @Override
            protected void configure() {
                skip(destination.getUserInfo()); // skip mapping the full object
            }
        };
        this.configuredModelMapper.addMappings(map);
    }

    @Override
    public UserAddressDto entityToDto(UserAddress entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDto'");
    }

    @Override
    public UserAddress dtoToEntity(UserAddressDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntity'");
    }

    @Override
    public UserAddressDto entityToDtoPartial(UserAddress entity) {
        return this.configuredModelMapper.map(entity, UserAddressDto.class);
    }

    @Override
    public UserAddress dtoToEntityPartial(UserAddressDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }
    
}
