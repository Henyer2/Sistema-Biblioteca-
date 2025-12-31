package Conexion;

import Vistas.VistaRegistroLogin;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaRegistroLogin ventanaRegistroLogin = new VistaRegistroLogin();
            ventanaRegistroLogin.setVisible(true);

            ventanaRegistroLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        });
    }
}
