package com.arturfreire.catalogo_produtos.controller;

import com.arturfreire.catalogo_produtos.dto.ProdutoRequestDTO;
import com.arturfreire.catalogo_produtos.dto.ProdutoResponseDTO;
import com.arturfreire.catalogo_produtos.services.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController implements CatalogoProdutosApi {

    private final ProdutoService service;

    @PostMapping
    @Override
    public ResponseEntity<ProdutoResponseDTO> criar(
            @Valid @RequestBody ProdutoRequestDTO request) {

        log.info("Recebida solicitação de criação de produto");

        ProdutoResponseDTO criado = service.criar(request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.id())
                .toUri();

        log.info("Produto criado com sucesso. ID: {}", criado.id());

        return ResponseEntity.created(location).body(criado);
    }

    @GetMapping("/{id}")
    @Override
    public ProdutoResponseDTO buscar(@PathVariable Long id) {

        log.info("Recebida solicitação de busca do produto com ID: {}", id);

        ProdutoResponseDTO produto = service.buscarPorId(id);

        log.info("Produto encontrado com sucesso. ID: {}", produto.id());

        return produto;
    }

    @GetMapping
    @Override
    public Page<ProdutoResponseDTO> listar(
            @RequestParam(name = "categoria", required = false) String categoria,
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {

        log.info("Recebida solicitação de listagem de produtos");

        Page<ProdutoResponseDTO> produtos = service.listar(categoria, pageable);

        log.info("Listagem realizada com sucesso. Total de produtos: {}",
                produtos.getTotalElements());

        return produtos;
    }
}