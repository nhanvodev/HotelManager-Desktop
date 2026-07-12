package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddPaymentMethodController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditPaymentMethodController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.PaymentMethod;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class PaymentMethodController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaPttt;
    public TableView<PaymentMethod> tableviewpaymentmethod;
    @FXML
    private TableColumn<PaymentMethod, Integer> maptttcolumn;
    @FXML
    private TableColumn<PaymentMethod, String> ptttcolumn;
    @FXML
    private TableColumn<PaymentMethod, Integer> tinhtrangcolumn;
    @FXML
    void initialize(){
        maptttcolumn.setCellValueFactory(new PropertyValueFactory<>("MaPttt"));
        ptttcolumn.setCellValueFactory(new PropertyValueFactory<>("Pttt"));
        tinhtrangcolumn.setCellValueFactory(new PropertyValueFactory<>("TinhTrang"));
        tableviewpaymentmethod.setItems(dbAccess.getPaymentMethodList());

        tableviewpaymentmethod.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                PaymentMethod selectedpaymentmethod = tableviewpaymentmethod.getSelectionModel().getSelectedItem();
                if (selectedpaymentmethod != null) {
                    MaPttt = selectedpaymentmethod.getMaPttt();
                }
            }
        });
    }
    public void btn_add(ActionEvent event) throws IOException {
        showDialogAddPaymentMethod();
    }

    public void btn_edit(ActionEvent event) throws IOException {
        if (MaPttt != null){
            showDialogEditPaymentMethod();
        }
    }

    public void btn_delete(ActionEvent event) {
        if (MaPttt != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Phương thức thanh toán!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa phương thức thanh toán này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deletePaymentMethod(MaPttt);
                tableviewpaymentmethod.setItems(dbAccess.getPaymentMethodList());
            }
        }
    }
    private void showDialogAddPaymentMethod() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addpaymentmethod.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddPaymentMethodController addPaymentMethodController = fxmlLoader.getController();
        addPaymentMethodController.setTableViewPaymentMethod(tableviewpaymentmethod);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditPaymentMethod() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editpaymentmethod.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        EditPaymentMethodController editPaymentMethodController = fxmlLoader.getController();
        editPaymentMethodController.setTableViewPaymentMethod(MaPttt, tableviewpaymentmethod);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
}
