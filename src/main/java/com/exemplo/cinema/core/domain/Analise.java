package com.exemplo.cinema.core.domain;

public class Analise {
    private Integer id;
    private String texto;
    private Integer nota; // 0..10

    public Analise(Integer id, String texto, Integer nota) {
        this.id = id;
        this.texto = texto;
        this.nota = nota;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
}
