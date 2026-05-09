package com.x.user.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;

import com.x.user.utility.UtilityFunction;

/**
 * Rules for mapping
 * - 
 */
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

    public List<D> entityListToDtoList(List<E> entityList) {
        return UtilityFunction.getStream(entityList).map(this::entityToDto).collect(Collectors.toList());
    }
}
