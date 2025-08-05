package com.exemplo.cinema.core.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Filme {
    private Integer id;
    private String titulo;
    private String sinopse;
    private String genero;
    private Integer ano;

    private final List<Analise> analises = new ArrayList<>();

    public Filme(Integer id, String titulo, String sinopse, String genero, Integer ano) {
        this.id = id;
        this.titulo = titulo;
        this.sinopse = sinopse;
        this.genero = genero;
        this.ano = ano;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public List<Analise> getAnalises() { return analises; }
    public void adicionarAnalise(Analise a) { this.analises.add(a); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Filme)) return false;
        Filme filme = (Filme) o;
        return Objects.equals(id, filme.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
