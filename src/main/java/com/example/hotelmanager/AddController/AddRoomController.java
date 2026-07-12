package com.example.hotelmanager.AddController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.RoomType;
import com.example.hotelmanager.model.Rooms;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;

public class AddRoomController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<Rooms> mtableviewrooms;
    public void setTableViewRoomType(TableView<Rooms> tableviewrooms) {
        this.mtableviewrooms = tableviewrooms;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private ComboBox<String> cbox_loaiphong;
    @FXML
    private ComboBox<String> cbox_tinhtrang;
    @FXML
    private Label tv_giaphong;
    @FXML
    void initialize(){
        cbox_loaiphong.setItems(dbAccess.getLoaiPhongList());
        ObservableList<String> tinhTrangList = FXCollections.observableArrayList("Đang Thuê", "Đang Trống","Bảo Trì");
        cbox_tinhtrang.setItems(tinhTrangList);
        cbox_loaiphong.setOnAction(event -> {
            String selectedLoaiPhong = cbox_loaiphong.getValue();
            if (selectedLoaiPhong != null) {
                tv_giaphong.setText("" + dbAccess.getGiaPhongByLoaiPhong(selectedLoaiPhong));
            }
        });
    }
    public void confirm(ActionEvent event) {
        int MaLP = dbAccess.getMaLPByLoaiPhong(cbox_loaiphong.getValue());
        String selectedTinhTrang = cbox_tinhtrang.getValue();
        if (MaLP == -1 || selectedTinhTrang == null) {
            return;
        }

        Rooms rooms = new Rooms(MaLP, selectedTinhTrang);

        boolean success = dbAccess.addRoom(rooms);

        if (success) {
            System.out.println("Thêm phòng thành công!");
            mtableviewrooms.setItems(dbAccess.getRoomsList());
            closeDialog();
        } else {
            showAlert("Thêm phòng thất bại!");
            closeDialog();
        }
    }

    public void cancel(ActionEvent event) {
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
