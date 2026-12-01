package com.aereolinea_bd_mysql.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.aereolinea_bd_mysql.dao.AvionDAO;
import com.aereolinea_bd_mysql.modelo.Avion;

public class VentanaAviones extends JPanel {

    private final AvionDAO avionDAO;
    private final DefaultTableModel modeloTabla;
    private final JTable tablaAviones;
    private final JButton btnActualizar;

    public VentanaAviones() {
        this.avionDAO = new AvionDAO();

        setLayout(new BorderLayout(10, 10));

        String[] columnas = {"codAvion", "tipo", "codBase", "nombre (Base)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaAviones = new JTable(modeloTabla);
        add(new JScrollPane(tablaAviones), BorderLayout.CENTER);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarAviones());

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.add(btnActualizar);
        add(panelInferior, BorderLayout.SOUTH);

        cargarAviones();
    }

    private void cargarAviones() {
        modeloTabla.setRowCount(0);
        try {
            List<Avion> lista = avionDAO.listarAvionesConBase();
            for (Avion avion : lista) {
                Object[] fila = {
                    avion.getCodAvion(),
                    avion.getTipo(),
                    avion.getCodBase(),
                    avion.getNombreBase()
                };
                modeloTabla.addRow(fila);
            }
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron aviones registrados.",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error al consultar los aviones en la base de datos:\n" + ex.getMessage(),
                "Error de conexion o consulta",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}