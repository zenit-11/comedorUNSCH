/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

import java.time.LocalDate;

public class MenuComedor {
    private String tipo;
    private double precio;
    private LocalDate fecha;

    public MenuComedor(String tipo) {
        this.tipo = tipo;
        this.fecha = LocalDate.now();

        switch (tipo) {
            case "Desayuno" -> this.precio = 0.50;
            case "Almuerzo" -> this.precio = 1.50;
            case "Cena"     -> this.precio = 1.00;
            case "Pase semanal" -> this.precio = 10.00;
            default -> this.precio = 0.0;
        }
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
