package com.exemplo.cinema.core.validation;

import com.exemplo.cinema.core.domain.Analise;

public class AnaliseValidator {
    public void validar(Analise a) {
        if (a.getTexto() == null || a.getTexto().isBlank())
            throw new IllegalArgumentException("Texto da análise é obrigatório");
        if (a.getNota() == null || a.getNota() < 0 || a.getNota() > 10)
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
    }
}
