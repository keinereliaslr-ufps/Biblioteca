package controller;

import biblioteca.Biblioteca;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.*;
import view.JFUsuario;

public class ControllerUsuario implements ActionListener {

    private JFUsuario frmUsuario;
    private Biblioteca biblioteca;

    public ControllerUsuario(JFUsuario frmUsuario,
            Biblioteca biblioteca) {

        this.frmUsuario = frmUsuario;
        this.biblioteca = biblioteca;

        this.frmUsuario.btnRegistrar.addActionListener(this);
        this.frmUsuario.btnBuscar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == frmUsuario.btnRegistrar) {
            registrarUsuario();
        }

        if (e.getSource() == frmUsuario.btnBuscar) {
            buscarUsuario();
        }
    }

    private void registrarUsuario() {

        String id = frmUsuario.txtId.getText();
        String nombre = frmUsuario.txtNombre.getText();
        String tipo = frmUsuario.cmbTipo.getSelectedItem().toString();
        
        
        if(id.isEmpty()){
        JOptionPane.showMessageDialog(null,"Debe ingresar el ID");
        return;
    }

    if(nombre.isEmpty()){
        JOptionPane.showMessageDialog(null,"Debe ingresar el nombre");
        return;
    }

    if(tipo.equals("Seleccionar")){
        JOptionPane.showMessageDialog(null,
                "Debe seleccionar un tipo de usuario");
        return;
    }
    
        Usuario usuario = null;

        switch (tipo) {

            case "Administrativo":
                usuario = new Administrativo(id, nombre);
                break;

            case "Estudiante":
                usuario = new Estudiante(id, nombre);
                break;

            case "Profesor":
                usuario = new Profesor(id, nombre);
                break;
        }

        if (usuario == null) {

            JOptionPane.showMessageDialog(null,
                    "Seleccione un tipo de usuario");

            return;
        }

        biblioteca.registrarUsuario(usuario);

        JOptionPane.showMessageDialog(null,
                "Usuario registrado correctamente");

        limpiar();

        mostrarUsuarios();
    }

    private void buscarUsuario() {

        String idBuscar = frmUsuario.txtId.getText();

        for (Usuario u : biblioteca.getUsuarios()) {

            if (u.getId().equals(idBuscar)) {

                frmUsuario.areaResults.setText(
                        "ID: " + u.getId()
                        + "\nNombre: " + u.getNombre()
                        + "\nTipo: "
                        + u.getClass().getSimpleName());

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Usuario no encontrado");
    }

    private void mostrarUsuarios() {

        String texto = "";

        for (Usuario u : biblioteca.getUsuarios()) {

            texto += "ID: " + u.getId()
                    + " | Nombre: " + u.getNombre()
                    + " | Tipo: "
                    + u.getClass().getSimpleName()
                    + "\n";
        }

        frmUsuario.areaResults.setText(texto);
    }

    private void limpiar() {

        frmUsuario.txtId.setText("");
        frmUsuario.txtNombre.setText("");
        frmUsuario.cmbTipo.setSelectedIndex(0);
    }
}