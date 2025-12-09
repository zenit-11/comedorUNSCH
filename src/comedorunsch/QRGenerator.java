/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

import java.time.LocalDate;
import java.time.LocalTime;

public class QRGenerator {

    // QR normal para desayuno/almuerzo/cena
    public static String generarQRServicio(Estudiante e, MenuComedor menu,
                                           LocalDate fecha, LocalTime hora) {
        return "TICKET|" + e.getCodigo() + "|" + menu.getTipo() + "|" +
               fecha + "|" + hora;
    }

    // QR para pase semanal
    public static String generarQRPaseSemanal(Estudiante e,
                                              LocalDate inicio,
                                              LocalDate fin) {
        return "PASE_SEMANAL|" + e.getCodigo() + "|" + inicio + "|" + fin;
    }
}
