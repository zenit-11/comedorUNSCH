/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comedorunsch;

public abstract class Usuario {
    protected String nombre;
    protected String dni;
    protected String correo;

    public Usuario(String nombre, String dni, String correo) {
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
    }

    public String getNombre() { return nombre; }

    public abstract void mostrarMenu();
}
