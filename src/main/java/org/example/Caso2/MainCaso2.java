package org.example.Caso2;


import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainCaso2 {
    public static void main(String[] args) {

        List<Producto> productos = List.of(
                new Producto("Parlante Bluetooth", "Audio", 45000, 12),
                new Producto("Lámpara LED", "Iluminación", 15000, 25),
                new Producto("Auriculares inalámbricos", "Audio", 60000, 9),
                new Producto("Cafetera Express", "Electrodomésticos", 110000, 6),
                new Producto("Mouse Pad XL", "Accesorios", 8000, 40),
                new Producto("Escritorio de madera", "Muebles", 97000, 5),
                new Producto("Refrigerador compacto", "Electrodomésticos", 220000, 3)

        );

        //Ejercicio 1: Listar los productos con precio mayor a 100, ordenados por precio descendente.
        int PrecioReferencia = 100000;
        List<Producto> productoMayor = productos.stream()
                .filter(p -> p.getPrecio() > PrecioReferencia)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        System.out.println("\n1) Producto con mayor precio a la referencia "+PrecioReferencia+": " + productoMayor);

        //Ejercicio 2: Agrupar productos por categoría y calcular el stock total.

        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));

        System.out.println("\n2) Productos agrupados: " + stockPorCategoria);

        //Ejercicio 3: Generar un String separando con “;” cada producto que contenga nombre y precio, usando map + collect(joining).

        String stringNombres = productos.stream()
                .map(Producto::getNombre)
                .collect(Collectors.joining(", "));

        System.out.println("\n3) String de productos: " + stringNombres);

        //Ejercicio 4: Calcular el precio promedio general y por categoría.

        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        System.out.println("\n4a) Promedio general de precios: " + promedioGeneral);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));

        System.out.println("\n4b) Promedio de precios por categoría:");
        promedioPorCategoria.forEach((cat, prom) ->
                System.out.println(cat + ": " + prom));


    }
}