/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.crud;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import Clases.Usuarios;

public class FXPrincipalController implements Initializable {

    @FXML
    private ComboBox<String> cbsexo;  // Importante que tenga @FXML

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Usuarios objUsuarios = new Usuarios();
        objUsuarios.mostrarSexoCombo(cbsexo);
    }
}
