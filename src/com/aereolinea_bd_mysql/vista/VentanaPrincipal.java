package com.aereolinea_bd_mysql.vista;

import java.awt.BorderLayout;
import java.awt.Image;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema de Aerol\u00ednea");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblBanner = crearBanner();
        if (lblBanner != null) {
            JPanel panelSuperior = new JPanel(new BorderLayout());
            panelSuperior.setBorder(BorderFactory.createEmptyBorder(8, 10, 0, 10));
            panelSuperior.add(lblBanner, BorderLayout.CENTER);
            add(panelSuperior, BorderLayout.NORTH);
        }

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Aviones", new VentanaAviones());
        pestanas.addTab("Vuelos", new VentanaVuelos());
        pestanas.addTab("Viajes", new VentanaViajesPorVuelo());

        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelCentral.add(pestanas, BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);
    }

    private JLabel crearBanner() {
        try {
            URL urlImagen = getClass().getResource("/imagenes/logo.png");
            if (urlImagen == null) {
                return null;
            }
            ImageIcon iconoOriginal = new ImageIcon(urlImagen);
            if (iconoOriginal.getIconWidth() <= 0 || iconoOriginal.getIconHeight() <= 0) {
                return null;
            }
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(600, 120, Image.SCALE_SMOOTH);
            JLabel etiqueta = new JLabel(new ImageIcon(imagenEscalada));
            etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
            return etiqueta;
        } catch (Exception ex) {
            return null;
        }
    }
}