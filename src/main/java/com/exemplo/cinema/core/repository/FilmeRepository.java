package com.exemplo.cinema.core.repository;

import com.exemplo.cinema.core.domain.Filme;
import java.util.List;
import java.util.Optional;

public interface FilmeRepository {
    Filme salvar(Filme filme);
    Optional<Filme> buscarPorId(Integer id);
    List<Filme> listar();
    void remover(Integer id);
}
