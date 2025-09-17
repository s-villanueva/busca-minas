/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edu.upb.busca.mina;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * Ventana principal.
 * - Contiene controles (Filas, Columnas, Minas), botón "Nuevo" y el contador 🚩.
 * - Instancia y aloja el tablero (JPanelJuego).
 * - Aplica un estilo visual suave para Nimbus.
 */
public class BuscaMinaUI extends javax.swing.JFrame {

    public BuscaMinaUI() {
        initComponents();
        tuneControlsStyle(); // estiliza paneles/inputs/botón/label

        // Conecta el tablero con el label de banderas:
        jPanelJuego.setFlagListener((colocadas, total) ->
                lblFlags.setText("🚩 " + colocadas + " / " + total + " (restan " + Math.max(0, total - colocadas) + ")"));
    }

    /** Cambia la paleta de Nimbus (llamar antes de crear la UI). */
    public static void applyNimbusTheme() {
        UIManager.put("control",               new Color(245,247,252)); // fondos de paneles
        UIManager.put("nimbusLightBackground", new Color(252,253,255)); // fondo de componentes
        UIManager.put("nimbusBlueGrey",        new Color(200,205,215)); // bordes/sombras suaves
        UIManager.put("nimbusBase",            new Color(77,107,169));  // acento (focus/selección)
        UIManager.put("text",                  new Color(30,33,41));    // texto
        UIManager.put("nimbusFocus",           new Color(120,170,255)); // foco
        UIManager.put("info",                  new Color(240,244,255)); // tooltips
    }

    /** Ajustes visuales sin romper el GUI builder. */
    private void tuneControlsStyle() {
        getContentPane().setBackground(new Color(245,247,252));
        jPanel1.setOpaque(true);
        jPanel1.setBackground(new Color(245,247,252));

        // Panel superior “card”
        jPanel2.setOpaque(true);
        jPanel2.setBackground(new Color(241,244,250));
        jPanel2.setBorder(new CompoundBorder(
                new LineBorder(new Color(210,215,225), 1, true),
                new EmptyBorder(8,8,8,8)));

        // Inputs con bordes suaves
        JTextField[] tfs = { jTfFila, jTfColumnas, jTfMinas };
        for (JTextField tf : tfs) {
            tf.setBorder(new CompoundBorder(
                    new LineBorder(new Color(200,210,230), 1, true),
                    new EmptyBorder(4,6,4,6)));
            tf.setBackground(Color.white);
        }

        // Botón “Nuevo”
        jButton1.setFocusPainted(false);
        jButton1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jButton1.setOpaque(true);
        jButton1.setBackground(new Color(90,130,220));
        jButton1.setForeground(Color.white);
        jButton1.setBorder(new EmptyBorder(12,20,12,20));

        // Label contador como “badge”
        lblFlags.setOpaque(true);
        lblFlags.setBackground(new Color(248,250,255));
        lblFlags.setBorder(new CompoundBorder(
                new LineBorder(new Color(200,210,230), 1, true),
                new EmptyBorder(6,10,6,10)));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuItem4 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jTfFila = new javax.swing.JTextField("10");
        jLabel2 = new javax.swing.JLabel();
        jTfColumnas = new javax.swing.JTextField("10");
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTfMinas = new javax.swing.JTextField("10");
        lblFlags = new javax.swing.JLabel();

        // ¡OJO al orden! filas, columnas, minas
        jPanelJuego = new edu.upb.busca.mina.JPanelJuego(
                Integer.parseInt(jTfFila.getText()),
                Integer.parseInt(jTfColumnas.getText()),
                Integer.parseInt(jTfMinas.getText()));

        jMenuItem1.setText("jMenuItem1");
        jMenuItem2.setText("jMenuItem2");
        jMenuItem3.setText("jMenuItem3");
        jMenuItem4.setText("jMenuItem4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Columnas:");
        jLabel1.setText("Filas:");
        jLabel3.setText("Minas:");

        jTfFila.addActionListener(evt -> jTfFilaActionPerformed(evt));
        jTfColumnas.addActionListener(evt -> jTfColumnasActionPerformed(evt));
        jTfMinas.addActionListener(evt -> jTfMinasActionPerformed(evt));

        jButton1.setText("Nuevo");
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));

        // Label del contador de banderas (debajo del botón Nuevo)
        lblFlags.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFlags.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        lblFlags.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(180,180,180), 1, true));
        lblFlags.setText("🚩 0 / " + jTfMinas.getText() + " (restan " + jTfMinas.getText() + ")");

        // ----- Layout del panel de controles -----
        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel1)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jTfFila, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jTfColumnas, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jTfMinas, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 282, Short.MAX_VALUE)
                                .addComponent(lblFlags, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(17, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jTfFila, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel1))
                                        .addGap(9)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jTfColumnas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel2))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jTfMinas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel3)))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblFlags)))
                        .addContainerGap()
        );

        // ----- Layout del panel del tablero (placeholder de tamaño) -----
        javax.swing.GroupLayout jPanelJuegoLayout = new javax.swing.GroupLayout(jPanelJuego);
        jPanelJuego.setLayout(jPanelJuegoLayout);
        jPanelJuegoLayout.setHorizontalGroup(
                jPanelJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 492, Short.MAX_VALUE)
        );
        jPanelJuegoLayout.setVerticalGroup(
                jPanelJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 485, Short.MAX_VALUE)
        );

        // ----- Layout principal -----
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 4, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanelJuego, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanelJuego, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null); // centrar ventana
    }// </editor-fold>//GEN-END:initComponents

    // --- Handlers auto-generados (pueden quedar vacíos) ---
    private void jTfFilaActionPerformed(java.awt.event.ActionEvent evt) { /* no-op */ }
    private void jTfColumnasActionPerformed(java.awt.event.ActionEvent evt) { /* no-op */ }
    private void jTfMinasActionPerformed(java.awt.event.ActionEvent evt) { /* no-op */ }

    /**
     * Botón "Nuevo": valida y reinicia el tablero con los parámetros elegidos.
     */
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            int filas = Integer.parseInt(jTfFila.getText().trim());
            int columnas = Integer.parseInt(jTfColumnas.getText().trim());
            int minas = Integer.parseInt(jTfMinas.getText().trim());

            if (filas <= 0 || columnas <= 0) {
                JOptionPane.showMessageDialog(this, "Filas y columnas deben ser > 0", "Datos inválidos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (minas < 0 || minas >= filas * columnas) {
                JOptionPane.showMessageDialog(this, "Minas debe ser >= 0 y < filas*columnas", "Datos inválidos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            jPanelJuego.nuevoJuego(filas, columnas, minas);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Revisa los valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignore) {}
        // Aplica paleta ANTES de crear la ventana
        applyNimbusTheme();

        java.awt.EventQueue.invokeLater(() -> new BuscaMinaUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private edu.upb.busca.mina.JPanelJuego jPanelJuego;
    private javax.swing.JTextField jTfColumnas;
    private javax.swing.JTextField jTfFila;
    private javax.swing.JTextField jTfMinas;
    private javax.swing.JLabel lblFlags; // contador de banderas
    // End of variables declaration//GEN-END:variables
}
