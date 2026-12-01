package com.aereolinea_bd_mysql.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.aereolinea_bd_mysql.dao.ViajeDAO;
import com.aereolinea_bd_mysql.modelo.ViajeConsulta;

public class VentanaViajesPorVuelo extends JPanel {

    private final ViajeDAO viajeDAO;
    private final JTextField txtNumVuelo;
    private final JButton btnConsultar;
    private final DefaultTableModel modeloTabla;
    private final JTable tablaViajes;

    public VentanaViajesPorVuelo() {
        this.viajeDAO = new ViajeDAO();

        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JLabel lblNumVuelo = new JLabel("Numero de vuelo:");
        txtNumVuelo = new JTextField(12);
        btnConsultar = new JButton("Consultar");

        panelSuperior.add(lblNumVuelo);
        panelSuperior.add(txtNumVuelo);
        panelSuperior.add(btnConsultar);
        add(panelSuperior, BorderLayout.NORTH);

        String[] columnas = {"numVuelo", "fecha", "tipo (Avion)", "nombreP (Piloto)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaViajes = new JTable(modeloTabla);
        add(new JScrollPane(tablaViajes), BorderLayout.CENTER);

        btnConsultar.addActionListener(e -> consultarViajes());
        txtNumVuelo.addActionListener(e -> consultarViajes());
    }

    private void consultarViajes() {
        String texto = txtNumVuelo.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, ingrese un numero de vuelo.",
                "Campo vacio",
                JOptionPane.WARNING_MESSAGE
            );
            txtNumVuelo.requestFocus();
            return;
        }

        int numVuelo;
        try {
            numVuelo = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "El numero de vuelo debe ser un numero entero valido.",
                "Formato invalido",
                JOptionPane.WARNING_MESSAGE
            );
            txtNumVuelo.requestFocus();
            return;
        }

        modeloTabla.setRowCount(0);
        try {
            List<ViajeConsulta> resultados = viajeDAO.buscarViajesPorNumVuelo(numVuelo);
            for (ViajeConsulta item : resultados) {
                Object[] fila = {
                    item.getNumVuelo(),
                    item.getFecha(),
                    item.getTipoAvion(),
                    item.getNombrePiloto()
                };
                modeloTabla.addRow(fila);
            }

            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron viajes registrados para el numero de vuelo " + numVuelo + ".",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error al consultar los viajes en la base de datos:\n" + ex.getMessage(),
                "Error de conexion o consulta",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}