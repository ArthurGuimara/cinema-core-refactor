package com.exemplo.cinema.core.repository;

import com.exemplo.cinema.core.domain.Analise;
import java.util.Optional;

public interface AnaliseRepository {
    Analise salvar(Analise analise);
    Optional<Analise> buscarPorId(Integer id);
}
