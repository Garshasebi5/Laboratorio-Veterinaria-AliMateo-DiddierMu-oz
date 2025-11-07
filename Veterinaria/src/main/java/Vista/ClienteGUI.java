/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author Alima
 */
//import co.edu.udea.MVCDAO.controlador.ClienteControlador;

import Control.ClienteControlador;
import Vista.Instrucciones;
import javax.swing.*;

/**
 * @author Alima
 */
public class ClienteGUI extends javax.swing.JFrame {

    private final ClienteControlador control = new ClienteControlador();

    /**
     * Creates new form ClienteGUI
     */
    public ClienteGUI() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
  
    private void initComponents() {

        botonAceptar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        opcion = new javax.swing.JComboBox<>();
        nombre = new javax.swing.JTextField();
        labelNombre = new javax.swing.JLabel();
        labelId = new javax.swing.JLabel();
        labelNumeroContacto = new javax.swing.JLabel();
        labelDireccionContacto = new javax.swing.JLabel();
        labelNumMascotas = new javax.swing.JLabel();
        id = new javax.swing.JTextField();
        numeroContacto = new javax.swing.JTextField();
        direccionContacto = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        botonInstrucciones = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonAceptar.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        botonAceptar.setText("Aceptar");
        botonAceptar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAceptarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        jLabel1.setText("Seleccione una de las opciones");

        opcion.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        opcion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Agregar cliente", "Consultar cliente", "Actualizar cliente", "Listar clientes", "Eliminar cliente"}));
        opcion.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionActionPerformed(evt);
            }
        });

        nombre.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N

        labelNombre.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        labelNombre.setText("Nombre(s)");

        labelId.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        labelId.setText("Id(s)");

        labelNumeroContacto.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        labelNumeroContacto.setText("Género");

        labelDireccionContacto.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        labelDireccionContacto.setText("DireccionContacto");
        
        labelNumMascotas.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        labelNumMascotas.setText("DireccionContacto");
        
        id.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N

        numeroContacto.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N

        direccionContacto.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel7.setText("Registro de clientes");

        botonInstrucciones.setFont(new java.awt.Font("Candara", 0, 12)); // NOI18N
        botonInstrucciones.setText("Instrucciones");
        botonInstrucciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonInstruccionesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(87, 87, 87)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(botonInstrucciones)
                                        .addComponent(jLabel7)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addGap(33, 33, 33)
                                                .addComponent(opcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(labelId)
                                                        .addComponent(labelNumeroContacto)
                                                        .addComponent(labelNombre)
                                                        .addComponent(labelDireccionContacto)
                                                        .addComponent(labelNumMascotas))
                                                .addGap(47, 47, 47)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(direccionContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(botonAceptar)
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                                .addComponent(nombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                                                                .addComponent(id, javax.swing.GroupLayout.Alignment.LEADING)
                                                                .addComponent(numMascotas, javax.swing.GroupLayout.Alignment.LEADING)
                                                                .addComponent(numeroContacto, javax.swing.GroupLayout.Alignment.LEADING)))))
                                .addContainerGap(116, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                                .addComponent(botonInstrucciones)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(opcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel1))
                                .addGap(29, 29, 29)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(labelNumeroContacto, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(labelNombre))
                                                .addGap(24, 24, 24)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(labelId))
                                                .addGap(22, 22, 22)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(numMascotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(labelNumMascotas))
                                                .addGap(22, 22, 22)
                                                .addComponent(numeroContacto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(direccionContacto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(labelDireccionContacto))
                                .addGap(28, 28, 28)
                                .addComponent(botonAceptar)
                                .addGap(32, 32, 32))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAceptarActionPerformed
        switch (opcion.getSelectedItem().toString()) {
            case "Agregar cliente":
                control.almacenarCliente(id.getText().trim().toUpperCase(), nombre.getText().trim().toUpperCase(),
                        numeroContacto.getText().trim().toUpperCase(), direccionContacto.getText().trim(), Integer.parseInt(numMascotas.getText().trim()));
                break;
            case "Consultar cliente":
                control.consultarCliente(direccionContacto.getText().trim());
                break;
            case "Actualizar cliente":
                control.actualizarCliente(id.getText().trim().toUpperCase(), nombre.getText().trim().toUpperCase(),
                        numeroContacto.getText().trim().toUpperCase(), direccionContacto.getText().trim(), Integer.parseInt(numMascotas.getText().trim()));
                break;
            case "Listar clientes":
                control.listarClientes();
                break;
            case "Eliminar cliente":
                control.eliminarCliente(direccionContacto.getText().trim());
                break;
        }
    }//GEN-LAST:event_botonAceptarActionPerformed

    private void opcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionActionPerformed
        switch (opcion.getSelectedItem().toString()) {
            case "Agregar cliente":
                activarTodo();
                break;
            case "Consultar cliente":
                activarSoloDireccionContacto();
                break;
            case "Actualizar cliente":
                activarTodo();
                break;
            case "Listar clientes":
                activarSoloDireccionContacto();
                labelDireccionContacto.setEnabled(false);
                direccionContacto.setEnabled(false);
                break;
            case "Eliminar cliente":
                activarSoloDireccionContacto();
                break;
        }
    }//GEN-LAST:event_opcionActionPerformed

    private void botonInstruccionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonInstruccionesActionPerformed
        Instrucciones instrucciones = new Instrucciones();
        instrucciones.setVisible(true);
    }//GEN-LAST:event_botonInstruccionesActionPerformed

    public void activarTodo() {
        labelNombre.setEnabled(true);
        nombre.setEnabled(true);
        labelId.setEnabled(true);
        id.setEnabled(true);
        labelDireccionContacto.setEnabled(true);
        direccionContacto.setEnabled(true);
        labelNumeroContacto.setEnabled(true);
        numeroContacto.setEnabled(true);
        labelNumMascotas.setEnabled(true);
        numMascotas.setEnabled(true);
    }

    public void activarSoloDireccionContacto() {
        labelNombre.setEnabled(false);
        nombre.setEnabled(false);
        labelId.setEnabled(false);
        id.setEnabled(false);
        labelDireccionContacto.setEnabled(true);
        direccionContacto.setEnabled(true);
        labelNumeroContacto.setEnabled(false);
        numeroContacto.setEnabled(false);
        labelNumMascotas.setEnabled(false);
        numMascotas.setEnabled(false);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ClienteGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClienteGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClienteGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClienteGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClienteGUI().setVisible(true);
            }
        });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField id;
    private javax.swing.JButton botonAceptar;
    private javax.swing.JButton botonInstrucciones;
    private javax.swing.JTextField direccionContacto;
    private javax.swing.JTextField numeroContacto;
    private javax.swing.JTextField numMascotas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel labelId;
    private javax.swing.JLabel labelDireccionContacto;
    private javax.swing.JLabel labelNumeroContacto;
    private javax.swing.JLabel labelNombre;
    private javax.swing.JLabel labelNumMascotas;
    private javax.swing.JTextField nombre;
    private javax.swing.JComboBox<String> opcion;
    // End of variables declaration//GEN-END:variables
}
