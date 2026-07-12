package com.example.hotelmanager.AddController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.ChucVu;
import com.example.hotelmanager.model.RoomType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class AddChucVuController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<ChucVu> tableviewchucvu;
    public void setTableView(TableView<ChucVu> mtableviewchucvu) {
        this.tableviewchucvu = mtableviewchucvu;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private TextField edt_chucvu;
    @FXML
    private void confirm(ActionEvent event) {
        String chucvu = edt_chucvu.getText();

        if (chucvu.isEmpty()) {
            showAlert("Không được bỏ trống");
        } else {
            try {
                if (dbAccess.addChucVu(chucvu)) {
                    tableviewchucvu.setItems(dbAccess.getChucVuList());
                    closeDialog();
                } else {
                    showAlert("Thêm loại phòng thất bại");
                }
            } catch (NumberFormatException e) {
                showAlert("Giá phòng phải là số nguyên");
            }
        }
    }

    @FXML
    private void cancel(ActionEvent event) {
        closeDialog();
    }

    private void closeDialog() {
        Stage stage = (Stage) dialogPane.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
