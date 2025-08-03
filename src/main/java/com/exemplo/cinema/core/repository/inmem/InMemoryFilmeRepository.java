package com.exemplo.cinema.core.repository.inmem;

import com.exemplo.cinema.core.domain.Filme;
import com.exemplo.cinema.core.repository.FilmeRepository;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryFilmeRepository implements FilmeRepository {
    private final Map<Integer, Filme> db = new LinkedHashMap<>();
    private final AtomicInteger seq = new AtomicInteger(0);

    @Override public Filme salvar(Filme filme) {
        if (filme.getId() == null) filme.setId(seq.incrementAndGet());
        db.put(filme.getId(), filme);
        return filme;
    }
    @Override public Optional<Filme> buscarPorId(Integer id) { return Optional.ofNullable(db.get(id)); }
    @Override public List<Filme> listar() { return new ArrayList<>(db.values()); }
    @Override public void remover(Integer id) { db.remove(id); }
}
