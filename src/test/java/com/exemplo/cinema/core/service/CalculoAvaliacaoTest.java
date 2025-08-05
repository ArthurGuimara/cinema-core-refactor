
package com.exemplo.cinema.core.service;

import org.junit.Test;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

public class CalculoAvaliacaoTest {

    @Test
    public void deveCalcularMediaComDuasCasas() {
        double media = CalculoAvaliacao.calcularMedia(Arrays.asList(8.0, 7.5, 10.0));
        assertEquals(8.5, media, 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveLancarExcecaoListaVazia() {
        CalculoAvaliacao.calcularMedia(Collections.emptyList());
    }

    @Test
    public void deveLancarExcecaoParaNotaForaDoIntervalo() {
        try {
            CalculoAvaliacao.calcularMedia(Arrays.asList(9.0, 11.0));
            fail("Deveria lançar IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            CalculoAvaliacao.calcularMedia(Arrays.asList(-1.0, 5.0));
            fail("Deveria lançar IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test(expected = NullPointerException.class)
    public void deveRejeitarListaNula() {
        CalculoAvaliacao.calcularMedia(null);
    }
}
