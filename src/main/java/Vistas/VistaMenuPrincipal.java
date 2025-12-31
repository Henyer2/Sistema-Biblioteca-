package Vistas;

import javax.swing.*;

public class VistaMenuPrincipal extends javax.swing.JFrame {

    private String nombreCliente;

    public VistaMenuPrincipal(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        initComponents();
        configurarEventos();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("MENU PRINCIPAL");

        jButton1.setText("Consulta de Vuelos");

        jButton2.setText("Reserva de Vuelos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(105, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(141, 141, 141))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(38, 38, 38)
                .addComponent(jButton1)
                .addGap(36, 36, 36)
                .addComponent(jButton2)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables

       private void configurarEventos() {
        // Abrir la ventana de consulta de vuelos
        jButton1.addActionListener(evt -> abrirConsultaVuelos());

        // Abrir la ventana de reserva de vuelos
        jButton2.addActionListener(evt -> abrirReservaVuelos());
    }

    private void abrirConsultaVuelos() {
        SwingUtilities.invokeLater(() -> {
            VistaConsultaVuelos ventanaConsulta = new VistaConsultaVuelos();
            ventanaConsulta.setVisible(true);
        });
    }

    private void abrirReservaVuelos() {
        SwingUtilities.invokeLater(() -> {
            VistaReservaVuelos ventanaReserva = new VistaReservaVuelos();
            ventanaReserva.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaMenuPrincipal menu = new VistaMenuPrincipal("Cliente Ejemplo");
            menu.setVisible(true);
        });
    }

}
