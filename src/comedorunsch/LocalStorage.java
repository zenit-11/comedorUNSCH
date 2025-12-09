package comedorunsch;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LocalStorage {

    private static final Path DATA_DIR = Paths.get("data");
    private static final Path STUDENTS = DATA_DIR.resolve("students.csv");
    private static final Path REGISTRO = DATA_DIR.resolve("registro_compras.csv");
    private static final Path TICKETS = DATA_DIR.resolve("tickets.csv");
    private static final Path VENTAS = DATA_DIR.resolve("ventas.csv");
    private static final Path PASES = DATA_DIR.resolve("pases_semanal.csv");

    static {
        try {
            if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);
            if (!Files.exists(STUDENTS)) Files.write(STUDENTS, new byte[0]);
            if (!Files.exists(REGISTRO)) Files.write(REGISTRO, new byte[0]);
            if (!Files.exists(TICKETS)) Files.write(TICKETS, new byte[0]);
            if (!Files.exists(VENTAS)) Files.write(VENTAS, new byte[0]);
            if (!Files.exists(PASES)) Files.write(PASES, new byte[0]);
        } catch (IOException e) {
            System.out.println("Error inicializando storage local: " + e.getMessage());
        }
    }

    // ---------- Estudiantes ----------
    public static synchronized String getStudentName(String codigo) {
        try {
            List<String> lines = Files.readAllLines(STUDENTS, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] parts = l.split(",", 4);
                if (parts.length >= 2 && parts[0].equals(codigo)) return parts[1];
            }
        } catch (IOException e) {
            System.out.println("Error leyendo students.csv: " + e.getMessage());
        }
        return null;
    }

    public static synchronized void insertStudent(String codigo, String nombre) {
        String line = String.join(",", codigo, nombre, "", "");
        try {
            Files.write(STUDENTS, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo students.csv: " + e.getMessage());
        }
    }

    // ---------- RegistroCompras ----------
    public static synchronized boolean yaComproHoy(String codigo, String tipo) {
        String hoy = LocalDate.now().toString();
        try {
            List<String> lines = Files.readAllLines(REGISTRO, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] p = l.split(",", 3);
                if (p.length >= 3 && p[0].equals(codigo) && p[1].equals(hoy) && p[2].equalsIgnoreCase(tipo)) return true;
            }
        } catch (IOException e) {
            System.out.println("Error leyendo registro_compras: " + e.getMessage());
        }
        return false;
    }

    public static synchronized void registrarCompra(String codigo, String tipo) {
        String line = String.join(",", codigo, LocalDate.now().toString(), tipo);
        try {
            Files.write(REGISTRO, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo registro_compras: " + e.getMessage());
        }
    }

    // ---------- Tickets / Ventas / Pases ----------
    // tickets.csv: id,codigo,tipo,precio,fecha,hora,medio,canal,usuario,qr
    public static synchronized int saveTicket(String codigo, String tipo, double precio, LocalDate fecha, String hora, String medio, String canal, String usuario, String qr) {
        int nextId = 1;
        try {
            List<String> lines = Files.readAllLines(TICKETS, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] p = l.split(",", 2);
                try { int id = Integer.parseInt(p[0]); if (id >= nextId) nextId = id + 1; } catch (Exception ex) { }
            }
            String line = String.join(",",
                    String.valueOf(nextId), codigo, tipo, String.valueOf(precio), fecha.toString(), hora, medio, canal, usuario, qr);
            Files.write(TICKETS, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
            return nextId;
        } catch (IOException e) {
            System.out.println("Error escribiendo tickets.csv: " + e.getMessage());
            return -1;
        }
    }

    public static synchronized void saveVenta(int idTicket) {
        String line = String.valueOf(idTicket);
        try {
            Files.write(VENTAS, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo ventas.csv: " + e.getMessage());
        }
    }

    // pases_semanal.csv: codigo,fecha_compra,fecha_inicio,fecha_fin,id_ticket,qr,estado
    public static synchronized void savePase(String codigo, LocalDate fechaCompra, LocalDate inicio, LocalDate fin, int idTicket, String qr) {
        String line = String.join(",", codigo, fechaCompra.toString(), inicio.toString(), fin.toString(), String.valueOf(idTicket), qr, "Vigente");
        try {
            Files.write(PASES, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo pases_semanal.csv: " + e.getMessage());
        }
    }

    public static synchronized List<String[]> getTicketsByDate(LocalDate fecha) {
        List<String[]> res = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(TICKETS, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] p = l.split(",", 10);
                if (p.length >= 6 && p[4].equals(fecha.toString())) res.add(p);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo tickets.csv: " + e.getMessage());
        }
        return res;
    }

    public static synchronized boolean hasPaseVigenteForNextWeek(String codigo) {
        try {
            LocalDate hoy = LocalDate.now();
            LocalDate nextMonday = hoy.plusWeeks(1).with(java.time.temporal.TemporalAdjusters.nextOrSame(java.time.DayOfWeek.MONDAY));
            List<String> lines = Files.readAllLines(PASES, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] p = l.split(",", 7);
                if (p.length >= 7 && p[0].equals(codigo)) {
                    LocalDate inicio = LocalDate.parse(p[2]);
                    String estado = p[6];
                    if (inicio.equals(nextMonday) && "Vigente".equalsIgnoreCase(estado)) return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo pases_semanal.csv: " + e.getMessage());
        }
        return false;
    }

    // Devuelve el estado del pase que coincida con los parámetros, o null si no existe
    public static synchronized String getPaseEstado(String codigo, LocalDate inicio, LocalDate fin, String qr) {
        try {
            List<String> lines = Files.readAllLines(PASES, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                String[] p = l.split(",", 7);
                if (p.length >= 7 && p[0].equals(codigo)) {
                    LocalDate ini = LocalDate.parse(p[2]);
                    LocalDate f = LocalDate.parse(p[3]);
                    String q = p[5];
                    String estado = p[6];
                    if (ini.equals(inicio) && f.equals(fin) && q.equals(qr)) return estado;
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo pases_semanal.csv: " + e.getMessage());
        }
        return null;
    }
}
