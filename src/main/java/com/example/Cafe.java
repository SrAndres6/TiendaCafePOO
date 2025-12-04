package com.example;

public class Cafe {
    // Atributos privados para encapsulación
    private String nombre;
    private String region;
    private double precioPorKilo;
    private float cantidadEnKilos;

    // Constructor para inicializar los atributos
    public Cafe(String nombre, String region, double precioPorKilo, float cantidadEnKilos) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precioPorKilo;
        this.cantidadEnKilos = cantidadEnKilos;
    }

    // Método mostrarInformacion(): imprime los detalles del café
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Región: " + region);
        System.out.println("Precio por kilo: " + precioPorKilo + " COP");
        System.out.println("Cantidad disponible: " + cantidadEnKilos + " kg");
    }

    // Método calcularPrecioTotal(): precioPorKilo * cantidadEnKilos
    public double calcularPrecioTotal() {
        return precioPorKilo * cantidadEnKilos;
    }

    // Método actualizarCantidad(float nuevaCantidad): actualiza la cantidad disponible
    public void actualizarCantidad(float nuevaCantidad) {
        if (nuevaCantidad >= 0) {
            this.cantidadEnKilos = nuevaCantidad;
        } else {
            System.out.println("La cantidad no puede ser negativa.");
        }
    }

    // Getters y Setters opcionales para mayor control
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getPrecioPorKilo() {
        return precioPorKilo;
    }

    public void setPrecioPorKilo(double precioPorKilo) {
        if (precioPorKilo > 0) {
            this.precioPorKilo = precioPorKilo;
        } else {
            System.out.println("El precio debe ser mayor que 0.");
        }
    }

    public float getCantidadEnKilos() {
        return cantidadEnKilos;
    }

    public void setCantidadEnKilos(float cantidadEnKilos) {
        if (cantidadEnKilos >= 0) {
            this.cantidadEnKilos = cantidadEnKilos;
        } else {
            System.out.println("La cantidad no puede ser negativa.");
        }
    }
}