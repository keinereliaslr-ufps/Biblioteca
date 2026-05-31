package controller;

import biblioteca.Biblioteca;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.*;
import view.JFLibro;

public class ControllerLibro implements ActionListener {

    private JFLibro frmLibro;
    private Biblioteca biblioteca;

    public ControllerLibro(JFLibro frmLibro,
            Biblioteca biblioteca) {

        this.frmLibro = frmLibro;
        this.biblioteca = biblioteca;

        frmLibro.btnRegistrar.addActionListener(this);
        frmLibro.btnBuscar.addActionListener(this);
        frmLibro.btnEditarCopias.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == frmLibro.btnRegistrar) {
            registrarLibro();
        }

        if (e.getSource() == frmLibro.btnBuscar) {
            buscarLibro();
        }

        if (e.getSource() == frmLibro.btnEditarCopias) {
            editarCopias();
        }
    }

    private void registrarLibro() {

        String titulo = frmLibro.txtTitulo.getText().trim();
        String autor = frmLibro.txtAutor.getText().trim();
        String issn = frmLibro.txtIssn.getText().trim();
        String anioTexto = frmLibro.txtAño.getText().trim();
        String editorial = frmLibro.txtEditorial.getText().trim();
        String copiasTexto = frmLibro.txtCopias.getText().trim();

        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese el título");
            return;
        }

        if (autor.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese el autor");
            return;
        }

        if (issn.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese el ISSN");
            return;
        }

        if (anioTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese el año");
            return;
        }

        if (editorial.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Ingrese la editorial");
            return;
        }

        Libro libro = null;

        try {

            int anio = Integer.parseInt(anioTexto);

            if (frmLibro.chkReferencia.isSelected()) {

                libro = new LibroReferencia(
                        titulo,
                        autor,
                        issn,
                        anio,
                        editorial);

            } else if (frmLibro.chkReferencia1.isSelected()) {

                int copias = Integer.parseInt(copiasTexto);

                libro = new LibroGeneral(
                        titulo,
                        autor,
                        issn,
                        anio,
                        editorial,
                        copias);
            } else {

                JOptionPane.showMessageDialog(null,
                        "Seleccione el tipo de libro");
                return;
            }

            biblioteca.registrarLibro(libro);

            JOptionPane.showMessageDialog(null,
                    "Libro registrado correctamente");

            limpiar();
            mostrarLibros();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(null,
                    "Año y copias deben ser numéricos");
        }
    }

    private void buscarLibro() {

        String tituloBuscar =
                frmLibro.txtTitulo.getText().trim();

        for (Libro l : biblioteca.getLibros()) {

            if (l.getTitulo().equalsIgnoreCase(tituloBuscar)) {

                frmLibro.areaResults.setText(
                        "Título: " + l.getTitulo()
                        + "\nAutor: " + l.getAutor()
                        + "\nISSN: " + l.getIssn()
                        + "\nAño: " + l.getAnioPublicacion()
                        + "\nEditorial: " + l.getEditorial()
                        + "\nCopias: " + l.getCopias()
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Libro no encontrado");
    }

    private void editarCopias() {

        String tituloBuscar =
                frmLibro.txtTitulo.getText().trim();

        for (Libro l : biblioteca.getLibros()) {

            if (l.getTitulo().equalsIgnoreCase(tituloBuscar)) {

                String nuevaCantidad =
                        JOptionPane.showInputDialog(
                                "Nueva cantidad de copias:");

                try {

                    int copias =
                            Integer.parseInt(nuevaCantidad);

                    l.setCopias(copias);

                    JOptionPane.showMessageDialog(null,
                            "Copias actualizadas");

                    mostrarLibros();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(null,
                            "Cantidad inválida");
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Libro no encontrado");
    }

  private void mostrarLibros() {

    String texto = "";

    for (Libro l : biblioteca.getLibros()) {

        texto += "====================================\n";
        texto += "Titulo: " + l.getTitulo() + "\n";
        texto += "Autor: " + l.getAutor() + "\n";
        texto += "ISSN: " + l.getIssn() + "\n";
        texto += "Año: " + l.getAnioPublicacion() + "\n";
        texto += "Editorial: " + l.getEditorial() + "\n";
        texto += "Copias: " + l.getCopias() + "\n";

        if(l instanceof LibroReferencia){
            texto += "Tipo: Referencia\n";
        }else{
            texto += "Tipo: Colección General\n";
        }

        texto += "====================================\n\n";
    }

    frmLibro.areaResults.setText(texto);
}

    private void limpiar() {

        frmLibro.txtTitulo.setText("");
        frmLibro.txtAutor.setText("");
        frmLibro.txtIssn.setText("");
        frmLibro.txtAño.setText("");
        frmLibro.txtEditorial.setText("");
        frmLibro.txtCopias.setText("");

        frmLibro.chkReferencia.setSelected(false);
        frmLibro.chkReferencia1.setSelected(false);
    }
}