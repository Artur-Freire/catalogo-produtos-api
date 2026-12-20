package com.arturfreire.catalogo_produtos.dto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        String categoria,
        BigDecimal preco
) {}