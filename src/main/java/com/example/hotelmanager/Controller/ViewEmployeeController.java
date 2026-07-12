package com.example.hotelmanager.Controller;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.NhanVien;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ViewEmployeeController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private Integer MaNV;
    private NhanVien nhanVien;
    public void setdata(int manv) {
        this.MaNV = manv;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label tv_manv;
    @FXML
    private Label tv_tennv;
    @FXML
    private Label tv_sdt;
    @FXML
    private Label tv_email;
    @FXML
    private Label tv_password;
    @FXML
    private Label tv_gioitinh;
    @FXML
    private Label tv_chucvu;
    @FXML
    void initialize(){
        Platform.runLater(() -> {
            if (MaNV != null) {
                nhanVien = dbAccess.getEmployeeByMaNV(MaNV);
                tv_manv.setText("" + nhanVien.getMaNV());
                tv_tennv.setText(nhanVien.getTenNV());
                tv_email.setText(nhanVien.getEmail());
                tv_sdt.setText(nhanVien.getSDT());
                tv_gioitinh.setText(nhanVien.getGioiTinh());
                tv_chucvu.setText(nhanVien.getTenCV());
                tv_password.setText(nhanVien.getPassword());
            }
        });
    }
    public void cancel(ActionEvent event) {
        closeDialog();
    }
    private void closeDialog() {
        Stage stage = (Stage) dialogPane.getScene().getWindow();
        stage.close();
    }
}
