
package com.exemplo.cinema.core.service;

import java.util.List;

public class CalculoAvaliacao {

    public static double calcularMedia(List<Double> avaliacoes) {
        if (avaliacoes == null) {
            throw new NullPointerException("A lista de avaliações não pode ser nula.");
        }
        if (avaliacoes.isEmpty()) {
            throw new IllegalArgumentException("A lista de avaliações não pode estar vazia.");
        }
        double soma = 0.0;
        for (Double nota : avaliacoes) {
            if (nota < 0.0 || nota > 10.0) {
                throw new IllegalArgumentException("Notas devem estar entre 0.0 e 10.0");
            }
            soma += nota;
        }
        return soma / avaliacoes.size();
    }
}
