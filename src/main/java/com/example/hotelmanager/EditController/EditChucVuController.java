package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.ChucVu;
import com.example.hotelmanager.model.RoomType;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditChucVuController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<ChucVu> tableviewchucvu;
    public Integer MaCV;
    private ChucVu chucVu;
    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label tv_macv;
    @FXML
    private TextField edt_chucvu;
    public void setMtableView(Integer maCV,TableView<ChucVu> mtableviewchucvu) {
        this.MaCV = maCV;
        this.tableviewchucvu = mtableviewchucvu;
    }
    @FXML
    void initialize(){
        Platform.runLater(() -> {
            if (MaCV != null) {
                chucVu = dbAccess.getChucVuByMaCV(MaCV);
                tv_macv.setText("" + chucVu.getMaCV());
                edt_chucvu.setText(chucVu.getTenCV());
            }
        });
    }
    @FXML
    private void confirm(ActionEvent event){
        String chucvu = edt_chucvu.getText();
        if (chucvu.isEmpty()) {
            showAlert("Không được bỏ trống");
        } else {
            try {
                if (dbAccess.updateChucVu(MaCV, chucvu)) {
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
