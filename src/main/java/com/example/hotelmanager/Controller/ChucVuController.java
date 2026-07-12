package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddChucVuController;
import com.example.hotelmanager.AddController.AddRoomTypeController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditChucVuController;
import com.example.hotelmanager.EditController.EditRoomTypeController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.ChucVu;
import com.example.hotelmanager.model.RoomType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class ChucVuController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaCV;
    @FXML
    public TableView<ChucVu> tableviewchucvu;
    @FXML
    private TableColumn<ChucVu, Integer> macvcolumn;
    @FXML
    private TableColumn<ChucVu, String> tencvcolumn;
    @FXML
    private TableColumn<ChucVu, Integer> sonvcolumn;

    @FXML
    void initialize(){
        macvcolumn.setCellValueFactory(new PropertyValueFactory<>("MaCV"));
        tencvcolumn.setCellValueFactory(new PropertyValueFactory<>("TenCV"));
        sonvcolumn.setCellValueFactory(new PropertyValueFactory<>("SoLuongNV"));
        tableviewchucvu.setItems(dbAccess.getChucVuList());

        tableviewchucvu.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                ChucVu selectedPhong = tableviewchucvu.getSelectionModel().getSelectedItem();

                if (selectedPhong != null) {
                    MaCV = selectedPhong.getMaCV();
                }
            }
        });
    }
    @FXML
    private void btn_edit(ActionEvent event) throws IOException {
        if (MaCV != null){
            showDialogEditRoomType();
        }
    }
    @FXML
    private void btn_add(ActionEvent event) throws IOException {
        showDialogAddRoomType();
    }
    @FXML
    private void btn_delete(ActionEvent event){
        if (MaCV != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Chức vụ!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa Chức vụ này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deleteChucVu(MaCV);
                tableviewchucvu.setItems(dbAccess.getChucVuList());
            }
        }
    }
    private void showDialogAddRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addchucvu.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddChucVuController addChucVuController = fxmlLoader.getController();

        addChucVuController.setTableView(tableviewchucvu);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editchucvu.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        // Lấy đối tượng AddRoomTypeController sau khi FXML đã được load
        EditChucVuController editChucVuController = fxmlLoader.getController();

        // Gọi phương thức để truyền tham chiếu của TableView
        editChucVuController.setMtableView(MaCV, tableviewchucvu);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
}
