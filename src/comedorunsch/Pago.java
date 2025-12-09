/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

public class Pago {
    private String metodo;
    private double monto;

    public Pago(String metodo, double monto) {
        this.metodo = metodo;
        this.monto = monto;
    }

    public void realizar() {
        System.out.println("\n? Pago con " + metodo + " por S/ " + monto);
    }

    public String getMetodo() {
        return metodo;
    }

    public double getMonto() {
        return monto;
    }
}
