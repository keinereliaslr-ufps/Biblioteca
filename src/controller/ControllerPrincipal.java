package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import biblioteca.Biblioteca;
import view.*;

public class ControllerPrincipal implements ActionListener {

    private Biblioteca biblioteca;

    private JFPrincipal frmPrincipal;
    private JFLibro frmLibros;
    private JFUsuario frmUsuarios;
    private JFPrestamo frmPrestamos;

    private ControllerUsuario controlUsuario;
    private ControllerLibro controlLibro;
    private ControllerPrestamo controlPrestamo;

    public ControllerPrincipal(JFPrincipal frmPrincipal) {

        this.frmPrincipal = frmPrincipal;

        biblioteca = new Biblioteca();

        frmPrincipal.btnLibros.addActionListener(this);
        frmPrincipal.btnUsuarios1.addActionListener(this);
        frmPrincipal.btnPrestamos.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == frmPrincipal.btnUsuarios1) {

            frmUsuarios = new JFUsuario();

            controlUsuario =
                    new ControllerUsuario(frmUsuarios, biblioteca);

            frmUsuarios.setLocationRelativeTo(null);
            frmUsuarios.setVisible(true);
        }

        if (e.getSource() == frmPrincipal.btnLibros) {

            frmLibros = new JFLibro();

            controlLibro =
                    new ControllerLibro(frmLibros, biblioteca);

            frmLibros.setLocationRelativeTo(null);
            frmLibros.setVisible(true);
        }

        if (e.getSource() == frmPrincipal.btnPrestamos) {

            frmPrestamos = new JFPrestamo();

            controlPrestamo =
                    new ControllerPrestamo(frmPrestamos, biblioteca);

            frmPrestamos.setLocationRelativeTo(null);
            frmPrestamos.setVisible(true);
        }
    }
}