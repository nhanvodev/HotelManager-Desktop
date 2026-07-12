package com.example.hotelmanager.AddController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.PaymentMethod;
import com.example.hotelmanager.model.Rooms;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddPaymentMethodController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<PaymentMethod> mtableviewpaymentmethod;
    public void setTableViewPaymentMethod(TableView<PaymentMethod> tableviewpaymentmethod) {
        this.mtableviewpaymentmethod = tableviewpaymentmethod;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private ComboBox<String> cbox_tinhtrang;
    @FXML
    private TextField edt_paymentmethod;
    @FXML
    void initialize(){
        ObservableList<String> tinhTrangList = FXCollections.observableArrayList("Sẵn sàng","Bảo trì");
        cbox_tinhtrang.setItems(tinhTrangList);
    }
    public void confirm(ActionEvent event) {
        String paymentmethod = edt_paymentmethod.getText();
        String selectedTinhTrang = cbox_tinhtrang.getValue();
        if (paymentmethod.isEmpty() || selectedTinhTrang == null) {
            return;
        }

        boolean success = dbAccess.addPaymentMethod(paymentmethod, selectedTinhTrang);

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
