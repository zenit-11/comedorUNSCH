/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

import java.time.LocalDate;

public class RegistroCompras {

    // ¿Ya compró ESTE TIPO hoy?
    public static boolean yaComproHoy(String codigo, String tipo) {
        return LocalStorage.yaComproHoy(codigo, tipo);
    }

    // Registrar la compra del día
    public static void registrar(String codigo, String tipo) {
        LocalStorage.registrarCompra(codigo, tipo);
    }
}
