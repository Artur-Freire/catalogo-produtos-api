package com.arturfreire.catalogo_produtos.controller;

import com.arturfreire.catalogo_produtos.dto.ProdutoRequestDTO;
import com.arturfreire.catalogo_produtos.dto.ProdutoResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Produtos", description = "Cadastro, consulta, atualização e exclusão de produtos")
public interface ProdutoControllerDocs {

    @Operation(summary = "Cadastra um produto")
    @ApiResponse(responseCode = "201", description = "Produto criado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    ResponseEntity<ProdutoResponseDTO> criar(ProdutoRequestDTO request);
    @Operation(summary = "Busca um produto pelo id")
    @ApiResponse(responseCode = "200", description = "Produto encontrado")
    @ApiResponse(responseCode = "400", description = "Id inválido")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    ProdutoResponseDTO buscar(Long id);
}