package Vistas;

import Conexion.Conexion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VistaConsultaVuelos extends javax.swing.JFrame {

    public VistaConsultaVuelos() {
        initComponents();
        configurarEventos();
        cargarAerolíneas();
        mostrarTodosLosVuelos();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField2 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();

        jLabel6.setText("Areolinea:");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Origen:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("CONSULTA DE VUELOS");

        jLabel3.setText("Destino:");

        jLabel4.setText("Vuelo Directo (1 o 0):");

        jButton1.setText("Buscar\n");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "VueloID ", "Aereolinea", "Origen", "Destino", "Fecha", "Hora", "Precio", "Asientos", "Estado", "Categoria", "Directo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel5.setText("Areolinea:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(10, 10, 10)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField4)
                        .addGap(24, 24, 24)
                        .addComponent(jButton1)
                        .addGap(45, 45, 45))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(jLabel7)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(299, 299, 299)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jButton1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
     private void configurarEventos() {
        jButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarVuelos();
            }
        });
    }

    private void mostrarTodosLosVuelos() {
        Conexion con = new Conexion();
        try (Connection conexion = con.obtenerConexion()) {
            String sql = "SELECT * FROM Vuelo WHERE AsientosDisponibles > 0";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("VueloID"),
                        rs.getString("Aerolinea"),
                        rs.getString("Origen"),
                        rs.getString("Destino"),
                        rs.getDate("Fecha"),
                        rs.getTime("Hora"),
                        rs.getDouble("Precio"),
                        rs.getInt("AsientosDisponibles"),
                        rs.getString("Estado"),
                        rs.getString("Categoria"),
                        rs.getBoolean("EsDirecto") ? "Sí" : "No"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar vuelos: " + e.getMessage());
        }
    }

    private void cargarAerolíneas() {
        Conexion con = new Conexion();
        try (Connection conexion = con.obtenerConexion()) {
            String sql = "SELECT DISTINCT Aerolinea FROM Vuelo";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            jComboBox1.addItem("Todas"); // Opción por defecto
            while (rs.next()) {
                jComboBox1.addItem(rs.getString("Aerolinea"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar aerolíneas: " + e.getMessage());
        }
    }

    private void buscarVuelos() {
    String origen = jTextField1.getText().trim();
    String destino = jTextField3.getText().trim();
    String vueloDirecto = jTextField4.getText().trim();
    String aerolineaSeleccionada = jComboBox1.getSelectedItem().toString();

    Conexion con = new Conexion();
    try (Connection conexion = con.obtenerConexion()) {
        // Construir la consulta SQL de forma dinámica
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM Vuelo WHERE AsientosDisponibles > 0 ");
        if (!origen.isEmpty()) {
            sqlBuilder.append("AND Origen = ? ");
        }
        if (!destino.isEmpty()) {
            sqlBuilder.append("AND Destino = ? ");
        }
        if (!vueloDirecto.isEmpty()) {
            sqlBuilder.append("AND EsDirecto = ? ");
        }
        if (!aerolineaSeleccionada.equals("Todas")) {
            sqlBuilder.append("AND Aerolinea = ? ");
        }

        PreparedStatement ps = conexion.prepareStatement(sqlBuilder.toString());

        // Asignar los valores a los parámetros dinámicamente
        int index = 1;
        if (!origen.isEmpty()) {
            ps.setString(index++, origen);
        }
        if (!destino.isEmpty()) {
            ps.setString(index++, destino);
        }
        if (!vueloDirecto.isEmpty()) {
            ps.setInt(index++, Integer.parseInt(vueloDirecto));
        }
        if (!aerolineaSeleccionada.equals("Todas")) {
            ps.setString(index, aerolineaSeleccionada);
        }

        ResultSet rs = ps.executeQuery();

        // Actualizar la tabla con los resultados
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                    rs.getInt("VueloID"),
                    rs.getString("Aerolinea"),
                    rs.getString("Origen"),
                    rs.getString("Destino"),
                    rs.getDate("Fecha"),
                    rs.getTime("Hora"),
                    rs.getDouble("Precio"),
                    rs.getInt("AsientosDisponibles"),
                    rs.getString("Estado"),
                    rs.getString("Categoria"),
                    rs.getBoolean("EsDirecto") ? "Sí" : "No"
            });
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al buscar vuelos: " + e.getMessage());
    }
}


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaConsultaVuelos ventana = new VistaConsultaVuelos();
            ventana.setVisible(true);
        });
    }
}




