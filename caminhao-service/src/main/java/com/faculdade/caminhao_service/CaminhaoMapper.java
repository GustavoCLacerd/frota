package com.faculdade.caminhao_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CaminhaoMapper {
    
    AtualizacaoCaminhao toAtualizacaoDto(Caminhao caminhao);
    
    @Mapping(target = "id", ignore = true)
    Caminhao toEntityFromAtualizacao(AtualizacaoCaminhao dto);
    
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(AtualizacaoCaminhao dto, @MappingTarget Caminhao caminhao);
    
}