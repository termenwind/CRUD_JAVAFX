package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javafx.scene.control.Alert;
import javafx.application.Platform;


public class Conexion {

    private String usuario = "root";         
    private String password = "";        
    private String baseDatos = "bdusuarios";  
    private String ip = "localhost";          
    private String puerto = "3306";           

    private Connection conexion;

    // Método para establecer conexión
    public void estableceConexion() {
        String url = "jdbc:mysql://" + ip + ":" + puerto + "/" + baseDatos 
                     + "?useSSL=false&serverTimezone=UTC";

        try {
            // Cargar driver JDBC MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer conexión
            conexion = DriverManager.getConnection(url, usuario, password);

            showAlert(Alert.AlertType.INFORMATION, "Conexión exitosa", 
                      "La conexión a la base de datos se ha establecido correctamente.");
        } catch (ClassNotFoundException e) {
            showAlert(Alert.AlertType.ERROR, "Error Driver", 
                      "No se encontró el driver JDBC: " + e.getMessage());
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error de conexión", 
                      "No se pudo conectar a la base de datos: " + e.getMessage());
        }
    }

    // Método para cerrar conexión
    public void cerrarConexion() {
        if (conexion != null) {
            try {
                if (!conexion.isClosed()) {
                    conexion.close();
                    showAlert(Alert.AlertType.INFORMATION, "Conexión cerrada", 
                              "La conexión a la base de datos se ha cerrado correctamente.");
                }
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Error al cerrar conexión", 
                          "No se pudo cerrar la conexión: " + e.getMessage());
            }
        }
    }

    // Método para mostrar alertas
    private void showAlert(Alert.AlertType tipo, String titulo, String mensaje) {
     
        Platform.runLater(() -> {
            Alert alerta = new Alert(tipo);
            alerta.setTitle(titulo);
            alerta.setHeaderText(null);
            alerta.setContentText(mensaje);
            alerta.showAndWait();
        });
    }


    public Connection getConexion() {
        return conexion;
    }
}
