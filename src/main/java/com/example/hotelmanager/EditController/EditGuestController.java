package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.Guest;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class EditGuestController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private Integer MaKH;
    private Guest guest;
    private TableView<Guest> mtableviewguests;
    private Label mtv_soluongguest;
    private Label mtv_soluongguestvip;
    public void setdata(int makh,Label tv_soluongguest, Label tv_soluongguestvip, TableView<Guest> tableviewguests) {
        this.MaKH = makh;
        this.mtv_soluongguest = tv_soluongguest;
        this.mtv_soluongguestvip = tv_soluongguestvip;
        this.mtableviewguests = tableviewguests;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private TextField edt_hoten;
    @FXML
    private TextField edt_diachi;
    @FXML
    private TextField edt_cccd;
    @FXML
    private TextField edt_sdt;
    @FXML
    private RadioButton rb_normal;
    @FXML
    private RadioButton rb_vip;
    private ToggleGroup toggleGroup;
    @FXML
    void initialize(){
        toggleGroup = new ToggleGroup();
        rb_normal.setToggleGroup(toggleGroup);
        rb_vip.setToggleGroup(toggleGroup);
        Platform.runLater(() -> {
            if (MaKH != null) {
                guest = dbAccess.getGuestByMaKH(MaKH);
                edt_hoten.setText(guest.getHoTen());
                edt_diachi.setText(guest.getDiaChi());
                edt_cccd.setText(guest.getCccd());
                edt_sdt.setText(guest.getSdt());
                if (guest.getAction().equals("Normal")) {
                    rb_normal.setSelected(true);
                } else if (guest.getAction().equals("Vip")) {
                    rb_vip.setSelected(true);
                }
            }
        });
        UnaryOperator<TextFormatter.Change> numberFilter = change -> {
            String newText = change.getControlNewText();
            if (Pattern.matches("\\d*", newText) && newText.length() <= 12) {
                return change;
            }
            return null;
        };
        TextFormatter<String> textFormatter = new TextFormatter<>(numberFilter);
        edt_cccd.setTextFormatter(textFormatter);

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
        String hoten = edt_hoten.getText();
        String diachi = edt_diachi.getText();
        String cccd = edt_cccd.getText();
        String sdt = edt_sdt.getText();
        RadioButton selectedRadioButton = (RadioButton) toggleGroup.getSelectedToggle();
        String action = "";
        if (selectedRadioButton != null) {
            action = selectedRadioButton.getText();
        }
        if (cccd.length() < 12){
            showAlert("Số căn cước công dân không hợp lệ");
            return;
        }
        if (sdt.length() < 10){
            showAlert("Số điện thoại không hợp lệ");
            return;
        }
        if (hoten.isEmpty() || diachi.isEmpty() || cccd.isEmpty() || sdt.isEmpty() || action.isEmpty()) {
            showAlert("Không được bỏ trống");
        } else {
            try {
                if (dbAccess.updateGuest(MaKH,hoten, diachi, cccd, sdt, action)) {
                    mtableviewguests.setItems(dbAccess.getGuestList());
                    mtv_soluongguest.setText(""+dbAccess.getGuestCount());
                    mtv_soluongguestvip.setText(""+dbAccess.getVipGuestCount());
                    closeDialog();
                } else {
                    showAlert("Cập nhật khách hàng thất bại");
                }
            } catch (Exception e) {
                showAlert("Error " + e);
            }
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
