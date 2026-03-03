package com.utez.pruebas.ejercicios;

import java.util.List;

public class BuscadorEstudiantes {

    public boolean existeEstudiante(List<String> estudiantes, String nombreBuscado) {
        if (estudiantes == null || nombreBuscado == null) return false;

        String buscado = nombreBuscado.trim().toLowerCase();

        for (int i = 0; i < estudiantes.size(); i++) { // FIX: < en lugar de <=
            String actual = estudiantes.get(i);
            if (actual == null) continue;

            if (actual.trim().toLowerCase().equals(buscado)) { // FIX: trim + ignore case
                return true;
            }
        }
        return false;
    }

    public double calcularPromedio(int[] notas) {
        if (notas == null || notas.length == 0) return 0.0; // FIX: null o vacío

        int suma = 0;
        int contador = 0;

        for (int n : notas) {
            if (n < 0) continue; // FIX: ignora negativas (o cambia a excepción si te piden)
            suma += n;
            contador++;
        }

        if (contador == 0) return 0.0; // por si todas eran negativas
        return (double) suma / contador; // FIX: división double real
    }
}