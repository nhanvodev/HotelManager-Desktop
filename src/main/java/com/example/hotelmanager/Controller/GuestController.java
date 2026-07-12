package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddGuestController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditGuestController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.Guest;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class GuestController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaKH;
    @FXML
    public TableView<Guest> tableviewguests;
    @FXML
    private TableColumn<Guest, Integer> makhcolumn;
    @FXML
    private TableColumn<Guest, Integer> tenkhcolumn;
    @FXML
    private TableColumn<Guest, String> diachicolumn;
    @FXML
    private TableColumn<Guest, String> cccdcolumn;
    @FXML
    private TableColumn<Guest, String> sdtcolumn;
    @FXML
    private TableColumn<Guest, String> actioncolumn;
    @FXML
    private Label tv_soluongguest;
    @FXML
    private  Label tv_soluongguestvip;
    @FXML
    void initialize(){
        tv_soluongguest.setText(""+dbAccess.getGuestCount());
        tv_soluongguestvip.setText(""+dbAccess.getVipGuestCount());
        makhcolumn.setCellValueFactory(new PropertyValueFactory<>("MaKH"));
        tenkhcolumn.setCellValueFactory(new PropertyValueFactory<>("HoTen"));
        diachicolumn.setCellValueFactory(new PropertyValueFactory<>("DiaChi"));
        cccdcolumn.setCellValueFactory(new PropertyValueFactory<>("Cccd"));
        sdtcolumn.setCellValueFactory(new PropertyValueFactory<>("Sdt"));
        actioncolumn.setCellValueFactory(new PropertyValueFactory<>("Action"));
        tableviewguests.setItems(dbAccess.getGuestList());

        tableviewguests.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                Guest selectedGuest = tableviewguests.getSelectionModel().getSelectedItem();

                if (selectedGuest != null) {
                    MaKH = selectedGuest.getMaKH();
                }
            }
        });
    }
    public void btn_add(ActionEvent event) throws IOException {
        showDialogAddRoomType();
    }

    public void btn_delete(ActionEvent event) {
        if (MaKH != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Khách hàng!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa khách hàng này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deleteGuest(MaKH);
                tableviewguests.setItems(dbAccess.getGuestList());
                tv_soluongguest.setText(""+dbAccess.getGuestCount());
                tv_soluongguestvip.setText(""+dbAccess.getVipGuestCount());
            }
        }
    }

    public void btn_edit(ActionEvent event) throws IOException {
        if (MaKH != null){
            showDialogEditRoomType();
        }
    }
    private void showDialogAddRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addguest.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddGuestController addGuestController = fxmlLoader.getController();

        addGuestController.setdata(tv_soluongguest, tv_soluongguestvip, tableviewguests);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editguest.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        // Lấy đối tượng AddRoomTypeController sau khi FXML đã được load
        EditGuestController editGuestController = fxmlLoader.getController();

        // Gọi phương thức để truyền tham chiếu của TableView
        editGuestController.setdata(MaKH,tv_soluongguest,tv_soluongguestvip, tableviewguests);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
}
