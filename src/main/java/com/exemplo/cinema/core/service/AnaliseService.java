package com.exemplo.cinema.core.service;

import com.exemplo.cinema.core.domain.Analise;
import com.exemplo.cinema.core.domain.Filme;
import com.exemplo.cinema.core.repository.AnaliseRepository;
import com.exemplo.cinema.core.repository.FilmeRepository;
import com.exemplo.cinema.core.validation.AnaliseValidator;

public class AnaliseService {
    private final AnaliseRepository analiseRepo;
    private final FilmeRepository filmeRepo;
    private final AnaliseValidator validator;

    public AnaliseService(AnaliseRepository analiseRepo,
                          FilmeRepository filmeRepo,
                          AnaliseValidator validator) {
        this.analiseRepo = analiseRepo;
        this.filmeRepo = filmeRepo;
        this.validator = validator;
    }

    public void adicionarAoFilme(Integer filmeId, Analise analise) {
        validator.validar(analise);
        Filme filme = filmeRepo.buscarPorId(filmeId)
                .orElseThrow(() -> new IllegalArgumentException("Filme não encontrado"));
        analiseRepo.salvar(analise);
        filme.adicionarAnalise(analise);
        filmeRepo.salvar(filme);
    }
}
