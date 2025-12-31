package Vistas;

import Conexion.Conexion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VistaReservaVuelos extends javax.swing.JFrame {

    public VistaReservaVuelos() {
        initComponents();
        configurarEventos();
        cargarVuelos();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("RESERVA DE VUELOS");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "VueloID", "Aereolinea", "Origen ", "Destino", "Fecha", "Hora", "Precio", "Asientos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setText("Preferencias:");

        jButton1.setText("Reservar Vuelo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(285, 285, 285)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(37, 37, 37)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(81, 81, 81)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 678, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables

      private void configurarEventos() {
        jButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarReserva();
            }
        });
    }

    private void cargarVuelos() {
        Conexion con = new Conexion();
        try (Connection conexion = con.obtenerConexion()) {
            String sql = "SELECT VueloID, Aerolinea, Origen, Destino, Fecha, Hora, Precio, AsientosDisponibles FROM Vuelo WHERE AsientosDisponibles > 0";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0); // Limpiar tabla

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("VueloID"),
                        rs.getString("Aerolinea"),
                        rs.getString("Origen"),
                        rs.getString("Destino"),
                        rs.getDate("Fecha"),
                        rs.getTime("Hora"),
                        rs.getDouble("Precio"),
                        rs.getInt("AsientosDisponibles")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar vuelos: " + e.getMessage());
        }
    }

    private void realizarReserva() {
        int filaSeleccionada = jTable1.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un vuelo.");
            return;
        }

        // Obtener datos del vuelo seleccionado
        int vueloID = (int) jTable1.getValueAt(filaSeleccionada, 0);
        String vueloInfo = "Vuelo: " + jTable1.getValueAt(filaSeleccionada, 1) + " - " +
                           jTable1.getValueAt(filaSeleccionada, 2) + " a " +
                           jTable1.getValueAt(filaSeleccionada, 3);
        double monto = (double) jTable1.getValueAt(filaSeleccionada, 6);
        String preferencias = jTextField1.getText();

        int clienteID = 1; 
        String nombreCliente = "Pablo García"; 
        String numeroTarjeta = "4111111111111111"; 

        Conexion con = new Conexion();
        try (Connection conexion = con.obtenerConexion()) {
            // Insertar la reserva en la base de datos
            String sql = "INSERT INTO Reserva (ClienteID, NombreCliente, VueloID, Preferencias) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, clienteID);
            ps.setString(2, nombreCliente);
            ps.setInt(3, vueloID);
            ps.setString(4, preferencias);
            ps.executeUpdate();

            // Obtener el ID de la reserva generada
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int reservaID = rs.getInt(1);

                // Mostrar mensaje de éxito
                JOptionPane.showMessageDialog(this, "Reserva realizada con éxito.");

                // Abrir la vista de compra de boleto
                SwingUtilities.invokeLater(() -> {
                    VistaCompraBoleto ventanaCompraBoleto = new VistaCompraBoleto(reservaID, clienteID, nombreCliente, numeroTarjeta, monto, vueloInfo);
                    ventanaCompraBoleto.setVisible(true);
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al realizar la reserva: " + e.getMessage());
        }
    }
}