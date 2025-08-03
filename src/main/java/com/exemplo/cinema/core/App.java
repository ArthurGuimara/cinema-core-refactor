package com.exemplo.cinema.core;

import com.exemplo.cinema.core.domain.Analise;
import com.exemplo.cinema.core.domain.Filme;
import com.exemplo.cinema.core.repository.inmem.InMemoryAnaliseRepository;
import com.exemplo.cinema.core.repository.inmem.InMemoryFilmeRepository;
import com.exemplo.cinema.core.service.AnaliseService;
import com.exemplo.cinema.core.service.FilmeService;
import com.exemplo.cinema.core.validation.AnaliseValidator;
import com.exemplo.cinema.core.validation.FilmeValidator;

public class App {
    public static void main(String[] args) {
        var filmeRepo = new InMemoryFilmeRepository();
        var analiseRepo = new InMemoryAnaliseRepository();

        var filmeService = new FilmeService(filmeRepo, new FilmeValidator());
        var analiseService = new AnaliseService(analiseRepo, filmeRepo, new AnaliseValidator());

        Filme f = new Filme(null, "Cidade de Deus", "Buscapé narra sua infância.", "Drama", 2002);
        f = filmeService.criarOuAtualizar(f);

        analiseService.adicionarAoFilme(f.getId(), new Analise(null, "Filme impactante", 10));

        System.out.println("Filmes cadastrados: " + filmeService.listar().size());
        System.out.println("Análises do filme: " + filmeService.buscar(f.getId()).getAnalises().size());
    }
}
