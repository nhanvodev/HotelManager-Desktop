package com.example.hotelmanager.AddController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.RoomType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class AddRoomTypeController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<RoomType> mtableViewRoomType;
    public void setTableViewRoomType(TableView<RoomType> tableViewRoomType) {
        this.mtableViewRoomType = tableViewRoomType;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private TextField edt_loaiphong;
    @FXML
    private TextField edt_giaphong;
    @FXML
    void initialize(){
        UnaryOperator<TextFormatter.Change> numberFilter = change -> {
            String newText = change.getControlNewText();
            if (Pattern.matches("\\d*", newText) && newText.length() <= 12) {
                return change;
            }
            return null;
        };
        TextFormatter<String> textFormatter = new TextFormatter<>(numberFilter);
        edt_giaphong.setTextFormatter(textFormatter);
    }
    @FXML
    private void confirm(ActionEvent event) {
        String loaiPhong = edt_loaiphong.getText();
        String giaPhong = edt_giaphong.getText();

        if (loaiPhong.isEmpty() || giaPhong.isEmpty()) {
            showAlert("Không được bỏ trống");
        } else {
            try {
                int giaPhongInt = Integer.parseInt(giaPhong);

                if (dbAccess.addRoomType(loaiPhong, giaPhongInt)) {
                    mtableViewRoomType.setItems(dbAccess.getRoomTypeList());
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
