package com.utez.pruebas.ejercicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuscadorEstudiantesTest {

    private BuscadorEstudiantes buscador;

    @BeforeEach
    void setUp() {
        buscador = new BuscadorEstudiantes();
    }


    @Test
    void nombrePresente_exactamenteIgual() {
        List<String> lista = Arrays.asList("Ana", "Juan");
        assertTrue(buscador.existeEstudiante(lista, "Ana"));
    }

    @Test
    void nombreNoPresente() {
        List<String> lista = Arrays.asList("Ana", "Juan");
        assertFalse(buscador.existeEstudiante(lista, "Pedro"));
    }

    @Test
    void nombrePresente_diferenteCase() {
        List<String> lista = Arrays.asList("Ana", "Juan");
        // Debería ser true, pero fallará
        assertTrue(buscador.existeEstudiante(lista, "juan"));
    }

    @Test
    void listaNula() {
        assertFalse(buscador.existeEstudiante(null, "Juan"));
    }

    @Test
    void recorridoCompleto_listaSinElemento() {
        List<String> lista = Arrays.asList("Ana", "Juan");
        assertFalse(buscador.existeEstudiante(lista, "Pedro"));
    }

    @Test
    void promedioNormal() {
        int[] notas = {100, 90, 80};
        assertEquals(90.0, buscador.calcularPromedio(notas));
    }

    @Test
    void promedioArrayVacio() {
        assertEquals(0.0, buscador.calcularPromedio(new int[]{}));
    }

    @Test
    void promedioArrayNulo() {
        assertEquals(0.0, buscador.calcularPromedio(null));
    }

    @Test
    void promedioUnaSolaNota() {
        int[] notas = {85};
        assertEquals(85.0, buscador.calcularPromedio(notas));
    }
}