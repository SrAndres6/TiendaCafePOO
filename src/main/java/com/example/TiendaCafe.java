package com.example;

public class TiendaCafe {
    public static void main(String[] args) {
        // Instanciamos tres cafés de diferentes regiones de Colombia
        Cafe cafeNarino = new Cafe("Café de Nariño", "Nariño", 25000, 10);
        Cafe cafeAntioquia = new Cafe("Café de Antioquia", "Antioquia", 22000, 8);
        Cafe cafeHuila = new Cafe("Café del Huila", "Huila", 28000, 12);

        // Mostrar información de cada café
        System.out.println("=== Inventario de la Tienda de Café ===");
        cafeNarino.mostrarInformacion();
        cafeAntioquia.mostrarInformacion();
        cafeHuila.mostrarInformacion();

        // Calcular y mostrar el precio total de cada café
        System.out.println("\n=== Precio Total de cada Café ===");
        System.out.println(cafeNarino.getNombre() + ": $" + cafeNarino.calcularPrecioTotal() + " COP");
        System.out.println(cafeAntioquia.getNombre() + ": $" + cafeAntioquia.calcularPrecioTotal() + " COP");
        System.out.println(cafeHuila.getNombre() + ": $" + cafeHuila.calcularPrecioTotal() + " COP");

        // Actualizar la cantidad de uno de los cafés
        System.out.println("\n=== Actualización de Inventario ===");
        cafeNarino.actualizarCantidad(15); // Se actualiza la cantidad de Café de Nariño
        cafeNarino.mostrarInformacion();
    }
}

