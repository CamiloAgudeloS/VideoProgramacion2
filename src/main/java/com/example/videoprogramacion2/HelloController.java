package com.example.videoprogramacion2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javax.swing.*;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        JOptionPane.showMessageDialog(null,"Hola gente de Youtube");
        JOptionPane.showMessageDialog(null,"Hola mundo");
        JOptionPane.showMessageDialog(null,"bienvenido profesor");
        JOptionPane.showMessageDialog(null,"bienvenido Pepe");


    }
}
