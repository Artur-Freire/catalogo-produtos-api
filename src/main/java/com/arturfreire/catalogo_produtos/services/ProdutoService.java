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
<<<<<<< HEAD
=======
import com.arturfreire.catalogo_produtos.exception.ParametroInvalidoException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.Set;
>>>>>>> origin/main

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
<<<<<<< HEAD
=======
    private static final Set<String> CAMPOS_ORDENAVEIS = Set.of("nome", "preco");

    public Page<ProdutoResponseDTO> listar(String categoria, Pageable pageable) {
        validarOrdenacao(pageable);
        Pageable estavel = comDesempate(pageable);
        Page<Produto> pagina = (categoria == null || categoria.isBlank())
                ? repository.findAll(estavel)
                : repository.findByCategoriaIgnoreCase(categoria.trim(), estavel);
        return pagina.map(mapper::toResponse);
    }

    private void validarOrdenacao(Pageable pageable) {
        pageable.getSort().forEach(ordem -> {
            if (!CAMPOS_ORDENAVEIS.contains(ordem.getProperty())) {
                throw new ParametroInvalidoException("A ordenação é permitida apenas por: nome, preco");
            }
        });
    }

    // Desempate por id: sem ele, itens com mesmo nome/preço podem repetir ou sumir entre páginas
    private Pageable comDesempate(Pageable pageable) {
        Sort sort = pageable.getSort().and(Sort.by("id"));
        return PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
    }
    @Transactional
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO request) {
        Produto produto = buscarEntidade(id);
        mapper.atualizar(request, produto);
        return mapper.toResponse(produto);
    }
    @Transactional
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ProdutoNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }
>>>>>>> origin/main
}