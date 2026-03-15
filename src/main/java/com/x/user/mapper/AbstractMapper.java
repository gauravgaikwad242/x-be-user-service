package com.x.user.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;

public abstract class AbstractMapper<E,D> {
    protected final ModelMapper modelMapper;
    protected final ModelMapper configuredModelMapper;

    public AbstractMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        this.modelMapper = modelMapper;
        this.configuredModelMapper = configuredModelMapper;
        this.configure();
    }

    public abstract void configure();
    public abstract D entityToDto(E entity);
    public abstract E dtoToEntity(D dto);
    public abstract D entityToDtoPartial(E entity);
    public abstract E dtoToEntityPartial(D dto);
}
