package controller;

import biblioteca.Biblioteca;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.*;
import view.JFPrestamo;

public class ControllerPrestamo implements ActionListener {

    private JFPrestamo frmPrestamo;
    private Biblioteca biblioteca;

    public ControllerPrestamo(JFPrestamo frmPrestamo,
            Biblioteca biblioteca) {

        this.frmPrestamo = frmPrestamo;
        this.biblioteca = biblioteca;

        frmPrestamo.btnRegistrar3.addActionListener(this);
        frmPrestamo.btnDevuelto.addActionListener(this);
        frmPrestamo.btnEliminar.addActionListener(this);

        cargarUsuarios();
        cargarLibros();
        mostrarPrestamos();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==frmPrestamo.btnRegistrar3){
            registrarPrestamo();
        }

        if(e.getSource()==frmPrestamo.btnDevuelto){
            marcarDevuelto();
        }
        if(e.getSource()==frmPrestamo.btnEliminar){
            eliminarPrestamo();
        }
    }

    private void cargarUsuarios(){

        frmPrestamo.cmbUsuarios.removeAllItems();

        for(Usuario u : biblioteca.getUsuarios()){
            frmPrestamo.cmbUsuarios.addItem(u);
        }
    }

    private void cargarLibros(){

        frmPrestamo.cmbLibros.removeAllItems();

        for(Libro l : biblioteca.getLibros()){
            frmPrestamo.cmbLibros.addItem(l);
        }
    }

  private void registrarPrestamo() {

    try {

        Usuario usuario =
                (Usuario) frmPrestamo.cmbUsuarios.getSelectedItem();

        Libro libro =
                (Libro) frmPrestamo.cmbLibros.getSelectedItem();

        if (usuario == null) {
            JOptionPane.showMessageDialog(null,
                    "Seleccione un usuario");
            return;
        }

        if (libro == null) {
            JOptionPane.showMessageDialog(null,
                    "Seleccione un libro");
            return;
        }

        if (frmPrestamo.txtFechaInicio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese la fecha de inicio");
            return;
        }

        if (frmPrestamo.txtFechaFin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese la fecha final");
            return;
        }

        SimpleDateFormat formato =
                new SimpleDateFormat("dd/MM/yyyy");

        Date fechaInicio =
                formato.parse(frmPrestamo.txtFechaInicio.getText().trim());

        Date fechaFin =
                formato.parse(frmPrestamo.txtFechaFin.getText().trim());

        if (fechaFin.before(fechaInicio)) {

            JOptionPane.showMessageDialog(null,
                    "La fecha final no puede ser menor que la fecha inicial");

            return;
        }

        long diferencia =
                fechaFin.getTime() - fechaInicio.getTime();

        long dias =
                diferencia / (1000 * 60 * 60 * 24);

        if (usuario instanceof Administrativo) {

            if (dias > 3) {

                JOptionPane.showMessageDialog(null,
                        "Los administrativos solo pueden prestar libros por máximo 3 días");

                return;
            }

        } else if (usuario instanceof Estudiante
                || usuario instanceof Profesor) {

            if (dias > 15) {

                JOptionPane.showMessageDialog(null,
                        "Los estudiantes y profesores solo pueden prestar libros por máximo 15 días");

                return;
            }
        }

        Prestamo prestamo = new Prestamo(
                fechaInicio,
                fechaFin,
                usuario,
                libro,
                Estado.PRESTADO
        );

        biblioteca.crearPrestamo(prestamo);

        JOptionPane.showMessageDialog(null,
                "Préstamo registrado correctamente");

        mostrarPrestamos();

        frmPrestamo.txtFechaInicio.setText("");
        frmPrestamo.txtFechaFin.setText("");

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Formato de fecha incorrecto.\nUse: dd/MM/yyyy");
    }
}

   private void mostrarPrestamos() {

    DefaultTableModel modelo =
            (DefaultTableModel) frmPrestamo.tablePrestamos.getModel();

    modelo.setRowCount(0);

    SimpleDateFormat formato =
            new SimpleDateFormat("dd/MM/yyyy");

    for (Prestamo p : biblioteca.getPrestamos()) {

        modelo.addRow(new Object[]{
            p.getUsuario().getNombre(),
            p.getLibro().getTitulo(),
            formato.format(p.getFechaPrestamo()),
            formato.format(p.getFechaDevolucion()),
            p.getEstado()
        });
    }
}

   private void marcarDevuelto(){

    int fila = frmPrestamo.tablePrestamos.getSelectedRow();

    if(fila==-1){

        JOptionPane.showMessageDialog(null,
                "Seleccione un préstamo");

        return;
    }

    Prestamo p = biblioteca.getPrestamos().get(fila);

    p.setEstado(Estado.DEVUELTO);

    JOptionPane.showMessageDialog(null,
            "Préstamo actualizado a DEVUELTO");

    mostrarPrestamos();
}

  private void eliminarPrestamo(){

    int fila = frmPrestamo.tablePrestamos.getSelectedRow();

    if(fila==-1){

        JOptionPane.showMessageDialog(null,
                "Seleccione un préstamo");

        return;
    }

    biblioteca.getPrestamos().remove(fila);

    mostrarPrestamos();

    JOptionPane.showMessageDialog(null,
            "Préstamo eliminado");
}
}