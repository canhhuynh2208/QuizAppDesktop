/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.utils;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/**
 *
 * @author admin
 */
public class MyAlert {
    private static MyAlert INSTANCE;
    private static final Alert alert = new Alert(Alert.AlertType.INFORMATION);

    private MyAlert() {
        alert.setTitle("quiz app");
        alert.setHeaderText("quiz app");
    }
    
    public static MyAlert getInstance(){
        if(INSTANCE == null)
            INSTANCE = new MyAlert();
        return INSTANCE;
    }
    
    public void showMsg(String content){
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    public Optional<ButtonType> showMsg(String content, Alert.AlertType type) {
        alert.setContentText(content);
        alert.setAlertType(type);
        return alert.showAndWait();
    }
}
