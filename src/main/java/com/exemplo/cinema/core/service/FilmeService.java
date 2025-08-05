package com.exemplo.cinema.core.service;

import com.exemplo.cinema.core.domain.Filme;
import com.exemplo.cinema.core.repository.FilmeRepository;
import com.exemplo.cinema.core.validation.FilmeValidator;
import java.util.List;

public class FilmeService {
    private final FilmeRepository repo;
    private final FilmeValidator validator;

    public FilmeService(FilmeRepository repo, FilmeValidator validator) {
        this.repo = repo;
        this.validator = validator;
    }

    public Filme criarOuAtualizar(Filme filme) {
        validator.validar(filme);
        return repo.salvar(filme);
    }

    public Filme buscar(Integer id) {
        return repo.buscarPorId(id).orElse(null);
    }

    public List<Filme> listar() { return repo.listar(); }

    public void remover(Integer id) { repo.remover(id); }
}
