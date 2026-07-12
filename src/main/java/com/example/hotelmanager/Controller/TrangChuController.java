package com.example.hotelmanager.Controller;

import com.example.hotelmanager.MainApplication;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class TrangChuController {
    private Stage stage;
    @FXML
    BorderPane borderpane;
    @FXML
    Label Dashboard;
    @FXML
    Label Booking;
    @FXML
    Label Guest;
    @FXML
    Label RoomType;
    @FXML
    Label Rooms;
    @FXML
    Label PaymentMethod;
    @FXML
    Label Employee;
    @FXML
    Label Logout;
    @FXML
    private void handleDashboardClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("dashboard.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handleBookingClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("booking.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handleGuestClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("guest.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handleRoomTypeClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("roomtypelist.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handleRoomsClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("roomslist.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handlePaymentMethodClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("paymentmethod.fxml"));
        borderpane.setCenter(view);
    }

    @FXML
    private void handleEmployeeClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("employee.fxml"));
        borderpane.setCenter(view);
    }
    @FXML
    private void handleOfficeClick() throws IOException {
        Pane view = FXMLLoader.load(MainApplication.class.getResource("chucvu.fxml"));
        borderpane.setCenter(view);
    }
    @FXML
    private void handleLogoutClick() throws IOException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Đăng xuất");
        alert.setHeaderText(null);
        alert.setContentText("Bạn có chắc chắn muốn đăng xuất?");

        ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
        ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().setAll(btnYes, btnNo);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == btnYes) {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("login.fxml"));
            Scene scene = new Scene(fxmlLoader.load());

            stage = new Stage();
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
            Logout.getScene().getWindow().hide();
        }
    }
}
