package com.example.hotelmanager.Controller;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    DatabaseAccess dbAccess = new DatabaseAccess();
    @FXML
    TextField edt_username;
    @FXML
    PasswordField edt_password;

    @FXML
    private void initialize() {

    }
    @FXML
    protected void btn_login(ActionEvent event)  {
        String username = edt_username.getText();
        String password = edt_password.getText();

        if (dbAccess.checkCredentials(username, password)) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("trangchu.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(scene);
                stage.centerOnScreen();
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Display error message
            showAlert("Tên khoản hoặc mật khẩu không đúng!!!");
        }
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Lỗi");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
