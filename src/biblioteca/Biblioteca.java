/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;
import java.util.ArrayList;
import model.*;
import view.*;
import controller.*;
/**
 *
 * @author Steven g
 */
public class Biblioteca {

     private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

     public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    
    
    public static void main(String[] args) {
      
        
        JFPrincipal principal= new JFPrincipal();
        ControllerPrincipal controlPrincipal= new ControllerPrincipal(principal);
        principal.setVisible(true);
    }
    
public void registrarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void crearPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public ArrayList<Prestamo> listarPrestamosActivos() {

        ArrayList<Prestamo> activos = new ArrayList<>();

        for (Prestamo p : prestamos) {

            if (p.getEstado() == Estado.PRESTADO) {
                activos.add(p);
            }
        }

        return activos;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }
}
