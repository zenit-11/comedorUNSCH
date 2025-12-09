/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package comedorunsch;

import java.time.LocalDate;
import java.util.Scanner;

public class SistemaComedor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== COMEDOR UNSCH =====");
        System.out.print("¿Eres Estudiante o Administrador? (E/A): ");
        String tipo = sc.nextLine().trim().toUpperCase();

        if (tipo.equals("E")) {
            modoEstudiante();
        } else if (tipo.equals("A")) {
            modoAdmin();
        } else {
            System.out.println("Opción inválida.");
        }
    }

    // ============================================================
    //                      MODO ESTUDIANTE
    // ============================================================
    private static void modoEstudiante() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== MODO ESTUDIANTE ===");
        System.out.print("Código universitario: ");
        String codigo = sc.nextLine().trim();

        // 1) Validar formato: 8 dígitos
        if (!codigo.matches("\\d{8}")) {
            System.out.println("❌ El código debe tener exactamente 8 dígitos.");
            return;
        }

        Estudiante estudiante;
        String nombre;

        try {
            // 2) Verificar si el estudiante ya existe (almacenamiento local)
            String nombreExistente = LocalStorage.getStudentName(codigo);
            if (nombreExistente != null) {
                nombre = nombreExistente;
                if (nombre == null || nombre.isBlank()) nombre = "Estudiante " + codigo;
            } else {
                // No existe → registrar automáticamente
                System.out.print("Nombre del estudiante: ");
                String nomIngresado = sc.nextLine().trim();
                if (nomIngresado.isEmpty()) nomIngresado = "Estudiante " + codigo;
                LocalStorage.insertStudent(codigo, nomIngresado);
                nombre = nomIngresado;
                System.out.println("✔ Estudiante registrado en el almacenamiento local.");
            }

            estudiante = new Estudiante(codigo, nombre);

            // 3) Menú de servicios
            System.out.println("\nSeleccione servicio:");
            System.out.println("1. Desayuno (0.50)");
            System.out.println("2. Almuerzo (1.50)");
            System.out.println("3. Cena (1.00)");
            System.out.println("4. Pase semanal (10.00)");
            System.out.print("Opción: ");
            int op = Integer.parseInt(sc.nextLine().trim());

            String tipoServicio = switch (op) {
                case 1 -> "Desayuno";
                case 2 -> "Almuerzo";
                case 3 -> "Cena";
                case 4 -> "Pase semanal";
                default -> null;
            };

            if (tipoServicio == null) {
                System.out.println("❌ Opción inválida.");
                return;
            }

            // 4) Verificar límite: 1 vez por tipo y día
            if (RegistroCompras.yaComproHoy(codigo, tipoServicio)) {
                System.out.println("❌ Ya compraste " + tipoServicio +
                                   " hoy. No puedes repetir el mismo servicio el mismo día.");
                return;
            }

            // 5) Regla extra: Pase semanal → solo 1 por semana (para la semana siguiente)
            if (tipoServicio.equalsIgnoreCase("Pase semanal")) {
                if (LocalStorage.hasPaseVigenteForNextWeek(codigo)) {
                    System.out.println("❌ Ya tienes un Pase Semanal vigente para la próxima semana.");
                    return;
                }
            }

            // 6) Crear menú, pago y ticket
            MenuComedor menu = new MenuComedor(tipoServicio);
            Pago pago = new Pago("Yape", menu.getPrecio());
            new Ticket(estudiante, menu, pago, "Digital", "Compra Digital");
            // RegistroCompras.registrar(codigo, tipoServicio);  // Ticket ya lo hace internamente

        } catch (Exception ex) {
            System.out.println("Error en modo estudiante: " + ex.getMessage());
        }
    }

 // ============================================================
//                     MODO ADMINISTRADOR
// ============================================================
private static void modoAdmin() {
    Scanner sc = new Scanner(System.in);

    System.out.println("\n=== MODO ADMINISTRADOR ===");
    System.out.print("Usuario: ");
    String u = sc.nextLine().trim().toLowerCase();

    System.out.print("Contraseña: ");
    String p = sc.nextLine().trim();

    // Autenticación con los 3 admins fijos
    Administrador admin = Administrador.autenticar(u, p);

    if (admin == null) {
        System.out.println("❌ Credenciales incorrectas.");
        return;
    }

    System.out.println("\n✔ Bienvenido, " + admin.getNombre());
    System.out.println("1. Registrar venta presencial");
    System.out.println("2. Generar reporte del día");
    System.out.print("Opción: ");
    int op = Integer.parseInt(sc.nextLine().trim());

    if (op == 1) {
        // Registrar venta presencial
        System.out.print("Código del estudiante: ");
        String codEst = sc.nextLine().trim();

        System.out.print("Nombre del estudiante: ");
        String nomEst = sc.nextLine().trim();
        if (nomEst.isEmpty()) nomEst = "Estudiante " + codEst;

        Estudiante e = new Estudiante(codEst, nomEst);

        System.out.println("\nServicio:");
        System.out.println("1. Desayuno");
        System.out.println("2. Almuerzo");
        System.out.println("3. Cena");
        System.out.println("4. Pase semanal");
        System.out.print("Opción: ");
        int opServ = Integer.parseInt(sc.nextLine().trim());

        String tipoServicio = switch (opServ) {
            case 1 -> "Desayuno";
            case 2 -> "Almuerzo";
            case 3 -> "Cena";
            case 4 -> "Pase semanal";
            default -> null;
        };

        if (tipoServicio == null) {
            System.out.println("❌ Opción de servicio inválida.");
            return;
        }

        MenuComedor menu = new MenuComedor(tipoServicio);
        System.out.print("Medio de pago (Efectivo/Yape): ");
        String medio = sc.nextLine().trim();
        if (medio.isEmpty()) medio = "Efectivo";

        // Aquí se usa el método que acabamos de definir en Administrador
        admin.registrarVentaPresencial(e, menu, medio);

    } else if (op == 2) {
        admin.generarReporte();
    } else {
        System.out.println("Opción inválida.");
    }
}


    // ============================================================
    //       Validación de ingreso por QR de Pase Semanal (opcional)
    // ============================================================
    public static void validarIngresoPaseSemanal(String qrLeido) {
        try {
            String[] partes = qrLeido.split("\\|");
            if (partes.length != 4 || !partes[0].equals("PASE_SEMANAL")) {
                System.out.println("❌ QR inválido.");
                return;
            }

            String codigo = partes[1];
            LocalDate inicio = LocalDate.parse(partes[2]);
            LocalDate fin = LocalDate.parse(partes[3]);
            LocalDate hoy = LocalDate.now();

            if (hoy.isBefore(inicio) || hoy.isAfter(fin)) {
                System.out.println("❌ Pase vencido o aún no vigente.");
                return;
            }

            String estado = LocalStorage.getPaseEstado(codigo, inicio, fin, qrLeido);
            if (estado == null) {
                System.out.println("❌ Pase no registrado.");
                return;
            }
            if (!"Vigente".equalsIgnoreCase(estado)) {
                System.out.println("❌ Pase no vigente (estado: " + estado + ").");
                return;
            }

            System.out.println("✔ Ingreso permitido con pase semanal.");

        } catch (Exception e) {
            System.out.println("Error validando QR: " + e.getMessage());
        }
    }
}
