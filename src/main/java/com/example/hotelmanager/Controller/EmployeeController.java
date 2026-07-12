package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddEmployeeController;
import com.example.hotelmanager.AddController.AddGuestController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditEmployeeController;
import com.example.hotelmanager.EditController.EditGuestController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.Guest;
import com.example.hotelmanager.model.NhanVien;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class EmployeeController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaNV;
    @FXML
    public TableView<NhanVien> tableviewemployees;
    @FXML
    private TableColumn<NhanVien, Integer> manvcolumn;
    @FXML
    private TableColumn<NhanVien, Integer> tennvcolumn;
    @FXML
    private TableColumn<NhanVien, String> emailcolumn;
    @FXML
    private TableColumn<NhanVien, String> sdtcolumn;
    @FXML
    private TableColumn<NhanVien, String> gioitinhcolumn;
    @FXML
    private TableColumn<NhanVien, String> chucvucolumn;

    @FXML
    void initialize(){
        manvcolumn.setCellValueFactory(new PropertyValueFactory<>("MaNV"));
        chucvucolumn.setCellValueFactory(new PropertyValueFactory<>("TenCV"));
        tennvcolumn.setCellValueFactory(new PropertyValueFactory<>("TenNV"));
        emailcolumn.setCellValueFactory(new PropertyValueFactory<>("Email"));
        sdtcolumn.setCellValueFactory(new PropertyValueFactory<>("SDT"));
        gioitinhcolumn.setCellValueFactory(new PropertyValueFactory<>("GioiTinh"));
        tableviewemployees.setItems(dbAccess.getEmployeeList());

        tableviewemployees.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                NhanVien selectedItem = tableviewemployees.getSelectionModel().getSelectedItem();

                if (selectedItem != null) {
                    MaNV = selectedItem.getMaNV();
                }
            }
        });
    }
    public void btn_add(ActionEvent event) throws IOException {
        showDialogAddRoomType();
    }
    public void btn_delete(ActionEvent event) {
        if (MaNV != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Nhân viên!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa Nhân viên này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deleteEmployee(MaNV);
                tableviewemployees.setItems(dbAccess.getEmployeeList());
            }
        }
    }

    public void btn_edit(ActionEvent event) throws IOException {
        if (MaNV != null){
            showDialogEditRoomType();
        }
    }
    public void btn_view(ActionEvent event) throws IOException {
        if (MaNV != null){
            showDialogViewEmployee();
        }
    }
    private void showDialogAddRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addemployee.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddEmployeeController addEmployeeController = fxmlLoader.getController();

        addEmployeeController.setTableView(tableviewemployees);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editemployee.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        EditEmployeeController editEmployeeController = fxmlLoader.getController();

        editEmployeeController.setTableView(MaNV, tableviewemployees);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogViewEmployee() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("viewemployee.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        ViewEmployeeController viewEmployeeController = fxmlLoader.getController();

        viewEmployeeController.setdata(MaNV);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
}
