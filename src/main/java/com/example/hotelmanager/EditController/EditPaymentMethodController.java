package com.example.hotelmanager.EditController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.PaymentMethod;
import com.example.hotelmanager.model.Rooms;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditPaymentMethodController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaPttt;
    private PaymentMethod paymentMethod;
    private TableView<PaymentMethod> mtableviewpaymentmethod;
    @FXML
    private DialogPane dialogPane;
    @FXML
    private ComboBox<String> cbox_tinhtrang;
    @FXML
    private TextField edt_paymentmethod;
    public void setTableViewPaymentMethod(Integer maPttt,TableView<PaymentMethod> tableviewpaymentmethod) {
        this.MaPttt = maPttt;
        this.mtableviewpaymentmethod = tableviewpaymentmethod;
    }
    @FXML
    void initialize(){
        Platform.runLater(() -> {
            if (MaPttt != null) {
                paymentMethod = dbAccess.getPaymentMethodByMaPttt(MaPttt);
                edt_paymentmethod.setText(paymentMethod.getPttt());
                cbox_tinhtrang.setValue(paymentMethod.getTinhTrang());

                ObservableList<String> tinhTrangList = FXCollections.observableArrayList("Sẵn sàng","Bảo trì");
                cbox_tinhtrang.setItems(tinhTrangList);
            }
        });
    }
    public void confirm(ActionEvent event) {
        String paymentmethod = edt_paymentmethod.getText();
        String selectedTinhTrang = cbox_tinhtrang.getValue();
        if (paymentmethod.isEmpty() || selectedTinhTrang == null) {
            return;
        }

        boolean success = dbAccess.updatePaymentMethod(MaPttt,paymentmethod, selectedTinhTrang);

        if (success) {
            System.out.println("Thêm phương thức thanh toán thành công!");
            mtableviewpaymentmethod.setItems(dbAccess.getPaymentMethodList());
            closeDialog();
        } else {
            showAlert("Thêm phương thức thanh toán thất bại!");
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
