package com.arturfreire.catalogo_produtos.exception;

import java.time.Instant;
import java.util.Map;

public record ErroResponse(
        int status,
        String mensagem,
        Map<String, String> campos,
        Instant timestamp)
{}