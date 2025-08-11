/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author angel
 */


import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Usuarios {

    public void mostrarSexoCombo(ComboBox<String> comboSexo) {
        if (comboSexo == null) {
            System.out.println("Error: El ComboBox recibido es null.");
            return;
        } else {
            System.out.println("ComboBox recibido correctamente.");
        }

        Conexion objConexion = new Conexion();
        objConexion.estableceConexion();
        Connection conn = objConexion.getConexion();

        Statement stmt = null;
        ResultSet rs = null;

        try {
            comboSexo.getItems().clear();
            comboSexo.getItems().add("Seleccione sexo");
            comboSexo.getSelectionModel().selectFirst();

            String sql = "SELECT idSexo, sexo FROM sexo";

            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);

            boolean hayDatos = false;
            while (rs.next()) {
                hayDatos = true;
                int idSexo = rs.getInt("idSexo");
                String nombreSexo = rs.getString("sexo");

                System.out.println("Recuperado: ID=" + idSexo + ", Sexo=" + nombreSexo);

                comboSexo.getItems().add(nombreSexo);
                comboSexo.getProperties().put("id_" + nombreSexo, idSexo);
            }

            if (!hayDatos) {
                System.out.println("La consulta no devolvió resultados.");
                Alert alerta = new Alert(AlertType.INFORMATION);
                alerta.setTitle("Información");
                alerta.setHeaderText(null);
                alerta.setContentText("No se encontraron registros en la tabla sexo.");
                alerta.showAndWait();
            }

        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al llenar ComboBox de sexos");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();

        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error cerrando recursos: " + e.getMessage());
            }
            objConexion.cerrarConexion();
        }
    }
}
