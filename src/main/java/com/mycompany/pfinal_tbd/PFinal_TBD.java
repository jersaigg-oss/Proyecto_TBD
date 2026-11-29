/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pfinal_tbd;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author Gemit
 */
public class PFinal_TBD {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se queda con el aspecto por defecto
        }

        // Probar la conexión antes de abrir la ventana
        try (Connection c = ConexionBD.get()) {
            System.out.println("Conectado a Oracle " + c.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a Oracle:\n" + e.getMessage()
                    + "\n\nRevisa src/main/resources/db.properties",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
