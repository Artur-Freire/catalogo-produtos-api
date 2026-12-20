package com.arturfreire.catalogo_produtos.services;

import com.arturfreire.catalogo_produtos.dto.ProdutoRequestDTO;
import com.arturfreire.catalogo_produtos.dto.ProdutoResponseDTO;
import com.arturfreire.catalogo_produtos.mapper.ProdutoMapper;
import com.arturfreire.catalogo_produtos.model.entity.Produto;
import com.arturfreire.catalogo_produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.arturfreire.catalogo_produtos.exception.ProdutoNaoEncontradoException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProdutoService {

    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;

    @Transactional
    public ProdutoResponseDTO criar(ProdutoRequestDTO request) {
        Produto produto = mapper.toEntity(request);
        return mapper.toResponse(repository.save(produto));
    }
    public ProdutoResponseDTO buscarPorId(Long id) {
        return mapper.toResponse(buscarEntidade(id));
    }

    private Produto buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }
}