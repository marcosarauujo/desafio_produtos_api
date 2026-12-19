package com.desafio.produtos.business.mapper;

import com.desafio.produtos.business.dto.in.CategoriaRequestDTO;
import com.desafio.produtos.business.dto.out.CategoriaResponseDTO;
import com.desafio.produtos.infrastructure.entity.Categoria;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    @Mapping(target = "id", ignore = true)
    Categoria toEntity(CategoriaRequestDTO dto);

    CategoriaResponseDTO toResponseDTO(Categoria entity);

    List<CategoriaResponseDTO> toResponseDTOList(List<Categoria> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateFromDTO(CategoriaRequestDTO dto, @MappingTarget Categoria entity);
}
