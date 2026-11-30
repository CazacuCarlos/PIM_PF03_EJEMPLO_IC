package com.pim.jrgs2526.pf03;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AppTest {

    @ParameterizedTest(name = "calcularNota({0}) devuelve 1 (aprobado)")
    @ValueSource(ints = {5, 6, 8, 10})
    public void testCalcularAprobado(int nota)
    {
        App main = new App();
        Assertions.assertEquals(1, main.calcularNota(nota));
    }

    @ParameterizedTest(name = "calcularNota({0}) devuelve -1 (suspenso)")
    @ValueSource(ints = {0, 2, 4})
    public void testCalcularSuspenso(int nota)
    {
        App main = new App();
        Assertions.assertEquals(-1, main.calcularNota(nota));
    }

    @ParameterizedTest(name = "calcularNota({0}) lanza IllegalArgumentException")
    @ValueSource(ints = {-1, 11, 63, Integer.MIN_VALUE, Integer.MAX_VALUE})
    public void testCalcularError(int nota)
    {
        App main = new App();
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> main.calcularNota(nota));
        Assertions.assertEquals("Error al calcular la nota", e.getMessage());
    }
}