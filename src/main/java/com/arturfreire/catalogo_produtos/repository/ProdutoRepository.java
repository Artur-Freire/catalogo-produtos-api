package com.arturfreire.catalogo_produtos.repository;

import com.arturfreire.catalogo_produtos.model.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}