/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Calendar;
import java.util.Date;
/**
 *
 * @author 
 */


public class Prestamo {

    private Date fechaPrestamo;
    private Date fechaDevolucion;
    private Estado estado;

    private Usuario usuario;
    private Libro libro;

    public Prestamo(Date fechaPrestamo, Date fechaDevolucion, Usuario usuario, Libro libro, Estado estado) {
        this.fechaDevolucion=fechaDevolucion;
        this.fechaPrestamo = fechaPrestamo;
        this.estado=estado;
        this.usuario = usuario;
        this.libro = libro;

        calcularFechaDevolucion();

        estado = Estado.PRESTADO;
    }

    public void calcularFechaDevolucion() {

        Calendar c = Calendar.getInstance();
        c.setTime(fechaPrestamo);

        c.add(Calendar.DAY_OF_MONTH,
                usuario.obtenerDiasPrestamo());

        fechaDevolucion = c.getTime();
    }

    public void marcarDevuelto() {
        estado = Estado.DEVUELTO;
    }

    public void verificarMulta() {

        Date hoy = new Date();

        if (estado == Estado.PRESTADO
                && hoy.after(fechaDevolucion)) {

            estado = Estado.MULTADO;
        }
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public Estado getEstado() {
        return estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    @Override
    public String toString() {
        return usuario.getNombre()
                + " - "
                + libro.getTitulo();
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    
    
}
