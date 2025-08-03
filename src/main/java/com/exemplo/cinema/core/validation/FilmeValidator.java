package com.exemplo.cinema.core.validation;

import com.exemplo.cinema.core.domain.Filme;

public class FilmeValidator {
    public void validar(Filme f) {
        if (f.getTitulo() == null || f.getTitulo().isBlank())
            throw new IllegalArgumentException("Título é obrigatório");
        if (f.getGenero() == null || f.getGenero().isBlank())
            throw new IllegalArgumentException("Gênero é obrigatório");
        if (f.getAno() == null || f.getAno() < 1895)
            throw new IllegalArgumentException("Ano inválido");
    }
}
