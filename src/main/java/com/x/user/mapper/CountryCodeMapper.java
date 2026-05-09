package com.x.user.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.x.user.dto.CountryCodeDto;
import com.x.user.entity.CountryCode;

@Component
public class CountryCodeMapper extends AbstractMapper<CountryCode, CountryCodeDto> {

    public CountryCodeMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper);
    }

    @Override
    public void configure() {
        PropertyMap<CountryCode, CountryCodeDto> map = new PropertyMap<CountryCode, CountryCodeDto>() {
            @Override
            protected void configure() {
                skip(destination.getAddresses()); // skip mapping the full object
            }
        };
        this.configuredModelMapper.addMappings(map);
    }

    @Override
    public CountryCodeDto entityToDto(CountryCode entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDto'");
    }

    @Override
    public CountryCode dtoToEntity(CountryCodeDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntity'");
    }

    @Override
    public CountryCodeDto entityToDtoPartial(CountryCode entity) {
        return this.configuredModelMapper.map(entity, CountryCodeDto.class);
    }

    @Override
    public CountryCode dtoToEntityPartial(CountryCodeDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }

}
