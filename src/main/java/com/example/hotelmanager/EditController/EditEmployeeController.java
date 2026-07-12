package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.Guest;
import com.example.hotelmanager.model.NhanVien;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class EditEmployeeController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private Integer MaNV;
    private NhanVien nhanVien;
    private TableView<NhanVien> tableviewemployees;
    public void setTableView(int manv,TableView<NhanVien> mtableviewemployees) {
        this.MaNV = manv;
        this.tableviewemployees = mtableviewemployees;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private ComboBox<String> cbox_chucvu;
    @FXML
    private Label tv_manv;
    @FXML
    private TextField edt_tennv;
    @FXML
    private TextField edt_email;
    @FXML
    private TextField edt_sdt;
    @FXML
    private TextField edt_password;
    @FXML
    private RadioButton rb_nam;
    @FXML
    private RadioButton rb_nu;
    private ToggleGroup toggleGroup;
    @FXML
    void initialize(){
        toggleGroup = new ToggleGroup();
        rb_nam.setToggleGroup(toggleGroup);
        rb_nu.setToggleGroup(toggleGroup);

        Platform.runLater(() -> {
            if (MaNV != null) {
                nhanVien = dbAccess.getEmployeeByMaNV(MaNV);
                tv_manv.setText("" + nhanVien.getMaNV());
                edt_tennv.setText(nhanVien.getTenNV());
                edt_email.setText(nhanVien.getEmail());
                edt_sdt.setText(nhanVien.getSDT());
                edt_password.setText(nhanVien.getPassword());
                if (nhanVien.getGioiTinh().equals("Nam")) {
                    rb_nam.setSelected(true);
                } else if (nhanVien.getGioiTinh().equals("Nữ")) {
                    rb_nu.setSelected(true);
                }
                cbox_chucvu.setValue(nhanVien.getTenCV());
            }
        });

        cbox_chucvu.setItems(dbAccess.getTenCVList());

        UnaryOperator<TextFormatter.Change> numberFilter1 = change -> {
            String newText = change.getControlNewText();
            if (Pattern.matches("\\d*", newText) && newText.length() <= 10) {
                return change;
            }
            return null;
        };
        TextFormatter<String> textFormatter1 = new TextFormatter<>(numberFilter1);
        edt_sdt.setTextFormatter(textFormatter1);
    }
    public void confirm(ActionEvent event) {
        int MaCV = dbAccess.getMaCVByTenCV(cbox_chucvu.getValue());
        String tennv = edt_tennv.getText();
        String email = edt_email.getText();
        String sdt = edt_sdt.getText();
        String pass = edt_password.getText();
        RadioButton selectedRadioButton = (RadioButton) toggleGroup.getSelectedToggle();
        String gioitinh = "";
        if (selectedRadioButton != null) {
            gioitinh = selectedRadioButton.getText();
        }
        if (MaCV == -1 || tennv.isEmpty() || email.isEmpty() || sdt.isEmpty() || gioitinh.isEmpty() || pass.isEmpty()) {
            return;
        }
        NhanVien nhanVien = new NhanVien(MaNV ,MaCV, tennv, email, sdt, gioitinh, pass);
        boolean success = dbAccess.updateEmployee(nhanVien);

        if (success) {
            tableviewemployees.setItems(dbAccess.getEmployeeList());
            closeDialog();
        } else {
            showAlert("Cập nhật nhân viên thất bại!");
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
