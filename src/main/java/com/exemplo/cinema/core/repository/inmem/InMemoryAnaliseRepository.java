package com.exemplo.cinema.core.repository.inmem;

import com.exemplo.cinema.core.domain.Analise;
import com.exemplo.cinema.core.repository.AnaliseRepository;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryAnaliseRepository implements AnaliseRepository {
    private final Map<Integer, Analise> db = new LinkedHashMap<>();
    private final AtomicInteger seq = new AtomicInteger(0);

    @Override public Analise salvar(Analise analise) {
        if (analise.getId() == null) analise.setId(seq.incrementAndGet());
        db.put(analise.getId(), analise);
        return analise;
    }
    @Override public Optional<Analise> buscarPorId(Integer id) { return Optional.ofNullable(db.get(id)); }
}
