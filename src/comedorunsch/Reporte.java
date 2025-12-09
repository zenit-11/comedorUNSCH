/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

import java.time.LocalDate;
import java.util.List;

public class Reporte {

    private int ds;   // desayunos
    private int al;   // almuerzos
    private int ce;   // cenas
    private int pase; // pases semanales
    private double total;

    public Reporte() {
        cargarDesdeAlmacenLocal();
    }

    private void cargarDesdeAlmacenLocal() {
        ds = al = ce = pase = 0;
        total = 0.0;

        List<String[]> tickets = LocalStorage.getTicketsByDate(LocalDate.now());
        for (String[] t : tickets) {
            // t: id,codigo,tipo,precio,fecha,hora,medio,canal,usuario,qr
            String tipo = t[2].toLowerCase();
            double precio = 0.0;
            try { precio = Double.parseDouble(t[3]); } catch (Exception ex) { }

            switch (tipo) {
                case "desayuno"     -> ds++;
                case "almuerzo"     -> al++;
                case "cena"         -> ce++;
                case "pase semanal" -> pase++;
            }
            total += precio;
        }
    }

    public void mostrarResumen() {
        System.out.println("\n📊 REPORTE DIARIO");
        System.out.println("Desayunos       : " + ds);
        System.out.println("Almuerzos       : " + al);
        System.out.println("Cenas           : " + ce);
        System.out.println("Pases Semanales : " + pase);
        System.out.println("TOTAL: S/ " + total);
    }
}
