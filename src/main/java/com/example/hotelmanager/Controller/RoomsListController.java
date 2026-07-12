package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddRoomController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditRoomController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.Rooms;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class RoomsListController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaPH;
    @FXML
    public TableView<Rooms> tableviewrooms;
    @FXML
    private TableColumn<Rooms, Integer> maphongcolumn;
    @FXML
    private TableColumn<Rooms, String> loaiphongcolumn;
    @FXML
    private TableColumn<Rooms, Integer> giaphongcolumn;
    @FXML
    private TableColumn<Rooms, String> tinhtrangcolumn;

    @FXML
    void initialize(){
        maphongcolumn.setCellValueFactory(new PropertyValueFactory<>("MaPH"));
        loaiphongcolumn.setCellValueFactory(new PropertyValueFactory<>("LoaiPhong"));
        giaphongcolumn.setCellValueFactory(new PropertyValueFactory<>("GiaPhong"));
        tinhtrangcolumn.setCellValueFactory(new PropertyValueFactory<>("TinhTrang"));
        tableviewrooms.setItems(dbAccess.getRoomsList());

        tableviewrooms.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                Rooms selectedPhong = tableviewrooms.getSelectionModel().getSelectedItem();

                if (selectedPhong != null) {
                    MaPH = selectedPhong.getMaPH();
                }
            }
        });
    }

    public void btn_add(ActionEvent event) throws IOException {
        showDialogAddRooms();
    }

    public void btn_edit(ActionEvent event) throws IOException {
        if (MaPH != null){
            showDialogEditRooms();
        }
    }

    public void btn_delete(ActionEvent event) {
        if (MaPH != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Phòng!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa Phòng này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deleteRoom(MaPH);
                tableviewrooms.setItems(dbAccess.getRoomsList());
            }
        }
    }
    private void showDialogAddRooms() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addroom.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddRoomController addRoomController = fxmlLoader.getController();
        addRoomController.setTableViewRoomType(tableviewrooms);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditRooms() throws IOException {
        if (MaPH != null){
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editroom.fxml"));
            DialogPane dialogPane = fxmlLoader.load();

            // Lấy đối tượng AddRoomTypeController sau khi FXML đã được load
            EditRoomController editRoomController = fxmlLoader.getController();

            // Gọi phương thức để truyền tham chiếu của TableView
            editRoomController.setMtableViewRoomType(MaPH, tableviewrooms);
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);

            dialog.showAndWait();
        }
    }
}
