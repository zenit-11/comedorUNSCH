/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;


public class Administrador {

    private String usuario;
    private String password;
    private String nombre;

    public Administrador(String usuario, String password, String nombre) {
        this.usuario = usuario;
        this.password = password;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // ================== LOGIN DE LOS 3 ADMINS FIJOS ==================
    public static Administrador autenticar(String user, String pass) {

        if (user.equalsIgnoreCase("zenit") && pass.equals("tr201104")) {
            return new Administrador("zenit", "tr201104", "Zenit Enciso");
        }

        if (user.equalsIgnoreCase("templar") && pass.equals("123abc")) {
            return new Administrador("templar", "123abc", "Templar Huamán");
        }

        if (user.equalsIgnoreCase("goku") && pass.equals("papitaconhuevo")) {
            return new Administrador("goku", "papitaconhuevo", "Goku Flores");
        }

        return null;
    }

    // ================== VENTA PRESENCIAL ==================
    public void registrarVentaPresencial(Estudiante e, MenuComedor menu, String medioPago) {
        // Aquí se crea el Pago con los 2 parámetros correctos
        Pago pago = new Pago(medioPago, menu.getPrecio());
        // El admin aparece como usuario que atendió
        new Ticket(e, menu, pago, "Presencial", nombre);
    }

    // ================== REPORTE DEL DÍA ==================
    public void generarReporte() {
        Reporte r = new Reporte();
        r.mostrarResumen();
    }
}


