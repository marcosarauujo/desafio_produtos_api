package com.desafio.produtos.business.mapper;

import com.desafio.produtos.business.dto.in.ProdutoRequestDTO;
import com.desafio.produtos.business.dto.out.ProdutoResponseDTO;
import com.desafio.produtos.infrastructure.entity.Produto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoriaMapper.class})
public interface ProdutoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    Produto toEntity(ProdutoRequestDTO dto);

    ProdutoResponseDTO toResponseDTO(Produto entity);

    List<ProdutoResponseDTO> toResponseDTOList(List<Produto> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    void updateFromDTO(ProdutoRequestDTO dto, @MappingTarget Produto entity);
}
