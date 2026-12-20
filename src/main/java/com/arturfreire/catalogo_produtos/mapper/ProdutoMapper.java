package com.arturfreire.catalogo_produtos.mapper;

import com.arturfreire.catalogo_produtos.dto.ProdutoRequestDTO;
import com.arturfreire.catalogo_produtos.dto.ProdutoResponseDTO;
import com.arturfreire.catalogo_produtos.model.entity.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    ProdutoResponseDTO toResponse(Produto produto);

    @Mapping(target = "id", ignore = true)
    Produto toEntity(ProdutoRequestDTO request);

    @Mapping(target = "id", ignore = true)
    void atualizar(ProdutoRequestDTO request, @MappingTarget Produto produto);
}