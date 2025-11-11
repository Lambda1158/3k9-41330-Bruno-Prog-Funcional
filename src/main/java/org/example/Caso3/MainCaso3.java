package org.example.Caso3;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainCaso3 {
    public static void main(String[] args) {
        List<Libro> libros = List.of(
                new Libro("El Quijote", "Cervantes", 12000, 10500),
                new Libro("Cien años de soledad", "Garcia Marquez", 18000, 19670),
                new Libro("Rayuela", "Cortazar", 15000, 1963),
                new Libro("El principito", "Saint-Exupery", 8000, 8430),
                new Libro("1984", "Orwell", 9500, 9490),
                new Libro("Fahrenheit 451", "Bradbury", 10000, 19530),
                new Libro("El amor en los tiempos del colera", "Garcia Marquez", 16000, 15850)
        );

        //Ejercicio 1: Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
        List<String> titulos = libros.stream()
                .filter(libro -> libro.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();

        System.out.println("Los libros con mas de 300 paginas: "+titulos);

        //Ejercicio 2: Calcular el promedio de páginas de todos los libros.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);

        System.out.println("Promedio de páginas: " + promedioPaginas);

        // Ejercicio 3: Agrupar los libros por autor y contar cuántos libros tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(Libro::getAutor, Collectors.counting()));

        librosPorAutor.forEach((autor, cantidad) ->
                System.out.println(autor + ": " + cantidad + " libros"));

        //Ejercicio 4: Obtener el libro más caro de la lista
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .ifPresent(libro -> System.out.println("El libro más caro es: " + libro.getTitulo() + " ($" + libro.getPrecio() + ")"));


    }
}

