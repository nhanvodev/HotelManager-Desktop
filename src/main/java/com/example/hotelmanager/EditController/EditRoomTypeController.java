package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.RoomType;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditRoomTypeController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<RoomType> mtableViewRoomType;
    public Integer MaLP;
    private RoomType roomType;
    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label tv_soloaiphong;
    @FXML
    private TextField edt_loaiphong;
    @FXML
    private TextField edt_giaphong;
    public void setMtableViewRoomType(Integer maLP,TableView<RoomType> mtableViewRoomType) {
        this.MaLP = maLP;
        this.mtableViewRoomType = mtableViewRoomType;
    }
    @FXML
    void initialize(){
        Platform.runLater(() -> {
            if (MaLP != null) {
                roomType = dbAccess.getRoomTypeByMaLP(MaLP);
                tv_soloaiphong.setText("" + roomType.getMaLP());
                edt_loaiphong.setText(roomType.getLoaiPhong());
                edt_giaphong.setText("" + roomType.getGiaPhong());
            }
        });
    }
    @FXML
    private void confirm(ActionEvent event){
        String mloaiPhong = edt_loaiphong.getText();
        String mgiaPhong = edt_giaphong.getText();
        if (mloaiPhong.isEmpty() || mgiaPhong.isEmpty()) {
            showAlert("Không được bỏ trống");
        } else {
            try {
                int giaPhongInt = Integer.parseInt(mgiaPhong);

                if (dbAccess.updateRoomType(MaLP, mloaiPhong, giaPhongInt)) {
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
