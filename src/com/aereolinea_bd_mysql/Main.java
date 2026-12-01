package com.aereolinea_bd_mysql;

import javax.swing.SwingUtilities;

import com.aereolinea_bd_mysql.vista.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}