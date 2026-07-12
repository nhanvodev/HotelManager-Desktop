package com.example.hotelmanager.Controller;

import com.example.hotelmanager.AddController.AddBookingController;
import com.example.hotelmanager.AddController.AddEmployeeController;
import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.ExcelExporter;
import com.example.hotelmanager.MainApplication;
import com.example.hotelmanager.model.HoaDon;
import com.example.hotelmanager.model.NhanVien;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.stage.FileChooser;
import org.apache.poi.ss.usermodel.Workbook;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.util.Optional;

public class BookingController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    public Integer MaHD;
    public Integer MaPH;
    public  String tinhtranghd;
    @FXML
    public TableView<HoaDon> tableviewhoadon;
    @FXML
    private TableColumn<HoaDon, Integer> mahdcolumn;
    @FXML
    private TableColumn<HoaDon, String> tenkhcolumn;
    @FXML
    private TableColumn<HoaDon, Integer> maphongcolumn;
    @FXML
    private TableColumn<HoaDon, String> checkincolumn;
    @FXML
    private TableColumn<HoaDon, String> checkoutcolumn;
    @FXML
    private TableColumn<HoaDon, String> ngaylaphdcolumn;
    @FXML
    private TableColumn<HoaDon, String> tongtiencolumn;
    @FXML
    private TableColumn<HoaDon, String> tinhtrangttcolumn;
    @FXML
    private TextField edt_hoadon;
    @FXML
    private ComboBox<String> cbox_boloc;
    @FXML
    void initialize(){
        mahdcolumn.setCellValueFactory(new PropertyValueFactory<>("MaHD"));
        tenkhcolumn.setCellValueFactory(new PropertyValueFactory<>("HoTen"));
        maphongcolumn.setCellValueFactory(new PropertyValueFactory<>("MaPH"));
        checkincolumn.setCellValueFactory(new PropertyValueFactory<>("Checkin"));
        checkoutcolumn.setCellValueFactory(new PropertyValueFactory<>("Checkout"));
        ngaylaphdcolumn.setCellValueFactory(new PropertyValueFactory<>("NgayLapHD"));
        tongtiencolumn.setCellValueFactory(new PropertyValueFactory<>("TongTien"));
        tinhtrangttcolumn.setCellValueFactory(new PropertyValueFactory<>("TinhTrangTT"));
        tableviewhoadon.setItems(dbAccess.getHoaDonList());

        tableviewhoadon.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 1) {

                HoaDon selectedItem = tableviewhoadon.getSelectionModel().getSelectedItem();

                if (selectedItem != null) {
                    MaHD = selectedItem.getMaHD();
                    MaPH = selectedItem.getMaPH();
                    tinhtranghd = selectedItem.getTinhTrangTT();
                }
            }
        });

        ObservableList<String> tinhTrangList = FXCollections.observableArrayList("Tất cả","Đã Thanh Toán", "Chưa Thanh Toán");
        cbox_boloc.setItems(tinhTrangList);
        cbox_boloc.setOnAction(event -> {
            String selected = cbox_boloc.getValue();
            if (selected.equals("Đã Thanh Toán")) {
                tableviewhoadon.setItems(dbAccess.getHoaDonBYTinhTrang(selected));
            }else if (selected.equals("Chưa Thanh Toán")){
                tableviewhoadon.setItems(dbAccess.getHoaDonBYTinhTrang(selected));
            }else if (selected.equals("Tất cả")){
                tableviewhoadon.setItems(dbAccess.getHoaDonList());
            }
        });
    }

    public void btn_thanhtoan(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận thanh toán");
        alert.setHeaderText(null);
        alert.setContentText("Bạn có chắc chắn muốn thanh toán hóa đơn này?");

        ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
        ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().setAll(btnYes, btnNo);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == btnYes) {
            boolean success = dbAccess.updateHoaDonStatus(MaHD, "Đã Thanh Toán");
            if (success) {
                boolean roomStatusUpdated = dbAccess.updateRoomStatus(MaPH, "Đang Trống");
                if (roomStatusUpdated) {
                    tableviewhoadon.setItems(dbAccess.getHoaDonList());
                    showAlert("Thanh toán thành công.");
                } else {
                    showAlert("Có lỗi xảy ra khi cập nhật hóa đơn.");
                }
            } else {
                showAlert("Có lỗi xảy ra khi cập nhật hóa đơn.");
            }
        }
    }
    public void btn_add(ActionEvent event) throws IOException {
        showDialogAddBooking();
    }
    private void showDialogAddBooking() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("addbooking.fxml"));
        DialogPane dialogPane = fxmlLoader.load();

        AddBookingController addBookingController = fxmlLoader.getController();

        addBookingController.setTableView(tableviewhoadon);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(dialogPane);

        dialog.showAndWait();
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void btn_cancel(ActionEvent event) {
        if (tinhtranghd.equals("Chưa Thanh Toán")){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xác nhận hủy đơn hàng");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn hủy hóa đơn này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                boolean success = dbAccess.updateHoaDonStatus(MaHD, "Đã bị hủy");
                if (success) {
                    boolean roomStatusUpdated = dbAccess.updateRoomStatus(MaPH, "Đang Trống");
                    if (roomStatusUpdated) {
                        tableviewhoadon.setItems(dbAccess.getHoaDonList());
                        showAlert("Hủy thành công thành công.");
                    } else {
                        showAlert("Có lỗi xảy ra khi hủy hóa đơn.");
                    }
                } else {
                    showAlert("Có lỗi xảy ra khi hủy hóa đơn.");
                }
            }
        }else {
            showAlert("Vui lòng chọn đơn hàng mốn hủy");
        }
    }
    public void btn_print(ActionEvent event) {
        HoaDon selectedHoaDon = tableviewhoadon.getSelectionModel().getSelectedItem();

        if (selectedHoaDon != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xác nhận in đơn hàng");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc muốn in hóa đơn này?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Chọn nơi lưu tệp Excel");
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));

                File file = fileChooser.showSaveDialog(null);
                if (file != null) {
                    String fileName = file.getAbsolutePath();
                    exportInvoiceToExcel(selectedHoaDon, fileName);
                    System.out.println("Hóa đơn đã được xuất ra tệp Excel: " + fileName);
                }
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Xác nhận in danh sách đơn hàng");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc muốn in danh sách hóa đơn?");

            ButtonType btnYes = new ButtonType("Có", ButtonBar.ButtonData.YES);
            ButtonType btnNo = new ButtonType("Không", ButtonBar.ButtonData.NO);

            alert.getButtonTypes().setAll(btnYes, btnNo);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == btnYes) {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Chọn nơi lưu tệp Excel");
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));

                File file = fileChooser.showSaveDialog(null);
                if (file != null) {
                    String fileName = file.getAbsolutePath();
                    ExcelExporter.exportToExcel(tableviewhoadon, fileName);
                    System.out.println("Dữ liệu đã được xuất ra tệp Excel: " + fileName);
                }
            }
        }
    }
    private void exportInvoiceToExcel(HoaDon hoaDon, String fileName) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("HoaDon Data");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Mã hóa đơn");
        headerRow.createCell(1).setCellValue("Tên khách hàng");
        headerRow.createCell(2).setCellValue("Mã phòng");
        headerRow.createCell(3).setCellValue("Checkin");
        headerRow.createCell(4).setCellValue("Checkout");
        headerRow.createCell(5).setCellValue("Ngày lập hóa đơn");
        headerRow.createCell(6).setCellValue("Tổng tiền");
        headerRow.createCell(7).setCellValue("Tình trạng thanh toán");

        Row dataRow = sheet.createRow(1);
        dataRow.createCell(0).setCellValue(hoaDon.getMaHD());
        dataRow.createCell(1).setCellValue(hoaDon.getHoTen());
        dataRow.createCell(2).setCellValue(hoaDon.getMaPH());
        dataRow.createCell(3).setCellValue(hoaDon.getCheckin());
        dataRow.createCell(4).setCellValue(hoaDon.getCheckout());
        dataRow.createCell(5).setCellValue(hoaDon.getNgayLapHD());
        dataRow.createCell(6).setCellValue(hoaDon.getTongTien());
        dataRow.createCell(7).setCellValue(hoaDon.getTinhTrangTT());

        try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void btn_search(ActionEvent event) {
        String input = edt_hoadon.getText();

        if (!input.isEmpty()) {
            try {
                int mahd = Integer.parseInt(input);
                if (dbAccess.getHoaDonBYMaHD(mahd) != null) {
                    tableviewhoadon.setItems(dbAccess.getHoaDonBYMaHD(mahd));
                } else {
                    showAlert("Không tìm thấy hóa đơn!!");
                }
            } catch (NumberFormatException e) {
                showAlert("Vui lòng nhập một số nguyên hợp lệ.");
            }
        } else {
            tableviewhoadon.setItems(dbAccess.getHoaDonList());
        }
    }
}
