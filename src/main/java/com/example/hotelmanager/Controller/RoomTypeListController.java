package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddRoomTypeController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.EditController.EditRoomTypeController;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.RoomType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;

import java.io.IOException;
import java.util.Optional;

public class RoomTypeListController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaLP;
    @FXML
    public TableView<RoomType> tableviewroomtype;
    @FXML
    private TableColumn<RoomType, Integer> maloaiphongcolumn;
    @FXML
    private TableColumn<RoomType, Integer> loaiphongcolumn;
    @FXML
    private TableColumn<RoomType, String> giaphongcolumn;

    @FXML
    void initialize(){
        maloaiphongcolumn.setCellValueFactory(new PropertyValueFactory<>("MaLP"));
        loaiphongcolumn.setCellValueFactory(new PropertyValueFactory<>("LoaiPhong"));
        giaphongcolumn.setCellValueFactory(new PropertyValueFactory<>("GiaPhong"));
        tableviewroomtype.setItems(dbAccess.getRoomTypeList());

        tableviewroomtype.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {
                // Lấy dữ liệu từ dòng được chọn
                RoomType selectedPhong = tableviewroomtype.getSelectionModel().getSelectedItem();

                if (selectedPhong != null) {
                    MaLP = selectedPhong.getMaLP();
                }
            }
        });
    }
    @FXML
    private void btn_edit(ActionEvent event) throws IOException {
        if (MaLP != null){
            showDialogEditRoomType();
        }
    }
    @FXML
    private void btn_add(ActionEvent event) throws IOException {
        showDialogAddRoomType();
    }
    @FXML
    private void btn_delete(ActionEvent event){
        if (MaLP != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xóa Loại Phòng!!");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn xóa Loại Phòng này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                dbAccess.deleteRoomType(MaLP);
                tableviewroomtype.setItems(dbAccess.getRoomTypeList());
            }
        }
    }
    private void showDialogAddRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addroomtype.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        // Lấy đối tượng AddRoomTypeController sau khi FXML đã được load
        AddRoomTypeController addRoomTypeController = fxmlLoader.getController();

        // Gọi phương thức để truyền tham chiếu của TableView
        addRoomTypeController.setTableViewRoomType(tableviewroomtype);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showDialogEditRoomType() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("editroomtype.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        // Lấy đối tượng AddRoomTypeController sau khi FXML đã được load
        EditRoomTypeController editRoomTypeController = fxmlLoader.getController();

        // Gọi phương thức để truyền tham chiếu của TableView
        editRoomTypeController.setMtableViewRoomType(MaLP, tableviewroomtype);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
}
