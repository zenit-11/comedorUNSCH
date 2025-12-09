/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

public class Ticket {

    private Estudiante estudiante;
    private MenuComedor menu;
    private Pago pago;
    private String canal;
    private String usuarioAdmin;
    private String qr;

    public Ticket(Estudiante estudiante, MenuComedor menu,
                  Pago pago, String canal, String usuarioAdmin) {
        this.estudiante = estudiante;
        this.menu = menu;
        this.pago = pago;
        this.canal = canal;
        this.usuarioAdmin = usuarioAdmin;

        pago.realizar();

        LocalDate hoy = LocalDate.now();
        LocalTime hora = LocalTime.now();

        if (menu.getTipo().equalsIgnoreCase("Pase semanal")) {
            // Pase semanal para la semana siguiente: lunes a sábado
            LocalDate inicio = hoy.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
            LocalDate fin = inicio.plusDays(5);
            this.qr = QRGenerator.generarQRPaseSemanal(estudiante, inicio, fin);
        } else {
            this.qr = QRGenerator.generarQRServicio(estudiante, menu, hoy, hora);
        }

        imprimirBoleta();
        guardar();
    }

    private void imprimirBoleta() {
        System.out.println("\n------------------------------------------------");
        System.out.println("   Universidad Nacional de San Cristobal de");
        System.out.println("                  Huamanga");
        System.out.println("            RUC: 20143660754");
        System.out.println("------------------------------------------------");
        System.out.println("Cliente: " + estudiante.getNombre());
        System.out.println("Código: " + estudiante.getCodigo());
        System.out.println("Servicio: " + menu.getTipo());
        System.out.println("Precio: S/ " + menu.getPrecio());
        System.out.println("Fecha: " + menu.getFecha() +
                           "  Hora: " + LocalTime.now().withNano(0));
        System.out.println("Pago: " + pago.getMetodo());
        System.out.println("Canal: " + canal);
        System.out.println("Admin: " + usuarioAdmin);
        System.out.println("QR: " + qr);
        System.out.println("------------------------------------------------\n");
    }

    private void guardar() {
        LocalDate hoy = LocalDate.now();
        LocalTime ahora = LocalTime.now().withNano(0);
        try {
            // 1) Guardar ticket localmente y obtener un id
            int idTicket = LocalStorage.saveTicket(
                    estudiante.getCodigo(), menu.getTipo(), menu.getPrecio(), hoy,
                    ahora.toString(), pago.getMetodo(), canal, usuarioAdmin, qr);

            if (idTicket != -1) {
                System.out.println("✔ Ticket guardado (id=" + idTicket + ") en almacenamiento local.");
                // 2) Registrar venta
                LocalStorage.saveVenta(idTicket);
                System.out.println("✔ Venta registrada (id_ticket = " + idTicket + ").");
            }

            // 3) Registrar compra diaria
            RegistroCompras.registrar(estudiante.getCodigo(), menu.getTipo());

            // 4) Si es pase semanal, guardar en pases
            if (menu.getTipo().equalsIgnoreCase("Pase semanal") && idTicket != -1) {
                LocalDate inicio = hoy.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
                LocalDate fin = inicio.plusDays(5);
                LocalStorage.savePase(estudiante.getCodigo(), hoy, inicio, fin, idTicket, qr);
                System.out.println("✔ Pase semanal registrado: " + inicio + " a " + fin);
            }

        } catch (Exception e) {
            System.out.println("❌ Error guardando ticket/venta/pase (local): " + e.getMessage());
        }
    }
}
