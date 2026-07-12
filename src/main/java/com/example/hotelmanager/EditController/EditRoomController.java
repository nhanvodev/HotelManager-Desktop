package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.RoomType;
import com.example.hotelmanager.model.Rooms;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditRoomController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<Rooms> tableviewrooms;
    public Integer MaPH;
    private Rooms rooms;
    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label tv_sophong;
    @FXML
    private ComboBox<String> cbox_loaiphong;
    @FXML
    private ComboBox<String> cbox_tinhtrang;
    @FXML
    private Label tv_giaphong;
    public void setMtableViewRoomType(Integer maPH, TableView<Rooms> mtableviewrooms) {
        this.MaPH = maPH;
        this.tableviewrooms = mtableviewrooms;
    }
    @FXML
    void initialize(){
        Platform.runLater(() -> {
            if (MaPH != null) {
                rooms = dbAccess.getRoomByMaPH(MaPH);
                tv_sophong.setText("" + MaPH);
                tv_giaphong.setText("" + rooms.getGiaPhong());
                cbox_loaiphong.setValue(rooms.getLoaiPhong());
                cbox_tinhtrang.setValue(rooms.getTinhTrang());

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
        });
    }
    public void confirm(ActionEvent event) {
        int MaLP = dbAccess.getMaLPByLoaiPhong(cbox_loaiphong.getValue());
        String selectedTinhTrang = cbox_tinhtrang.getValue();
        if (MaLP == -1 || selectedTinhTrang == null) {
            return;
        }

        boolean success = dbAccess.updateRoom(MaPH, MaLP, selectedTinhTrang);

        if (success) {
            System.out.println("Cập nhật phòng thành công!");
            tableviewrooms.setItems(dbAccess.getRoomsList());
            closeDialog();
        } else {
            showAlert("Cập nhật phòng thất bại!");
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
