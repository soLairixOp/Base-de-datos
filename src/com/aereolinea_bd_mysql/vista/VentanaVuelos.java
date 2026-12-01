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

import com.aereolinea_bd_mysql.dao.VueloDAO;
import com.aereolinea_bd_mysql.modelo.Vuelo;

public class VentanaVuelos extends JPanel {

    private final VueloDAO vueloDAO;
    private final DefaultTableModel modeloTabla;
    private final JTable tablaVuelos;
    private final JButton btnActualizar;

    public VentanaVuelos() {
        this.vueloDAO = new VueloDAO();

        setLayout(new BorderLayout(10, 10));

        String[] columnas = {"numVuelo", "ciuIni (Origen)", "ciuDes (Destino)", "hora"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaVuelos = new JTable(modeloTabla);
        add(new JScrollPane(tablaVuelos), BorderLayout.CENTER);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarVuelos());

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.add(btnActualizar);
        add(panelInferior, BorderLayout.SOUTH);

        cargarVuelos();
    }

    private void cargarVuelos() {
        modeloTabla.setRowCount(0);
        try {
            List<Vuelo> lista = vueloDAO.listarVuelosOrigenDestino();
            for (Vuelo vuelo : lista) {
                Object[] fila = {
                    vuelo.getNumVuelo(),
                    vuelo.getCiuIni(),
                    vuelo.getCiuDes(),
                    vuelo.getHora()
                };
                modeloTabla.addRow(fila);
            }
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron vuelos registrados.",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error al consultar los vuelos en la base de datos:\n" + ex.getMessage(),
                "Error de conexion o consulta",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}