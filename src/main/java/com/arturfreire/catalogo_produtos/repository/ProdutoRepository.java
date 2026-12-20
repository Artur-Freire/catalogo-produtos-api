package com.arturfreire.catalogo_produtos.repository;

import com.arturfreire.catalogo_produtos.model.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Filtro, ordenação e paginação acontecem no banco (WHERE, ORDER BY, LIMIT, OFFSET).
    // Por retornar Page, o Spring Data executa uma 2ª consulta (COUNT) para saber o total.
    Page<Produto> findByCategoriaIgnoreCase(String categoria, Pageable pageable);
}