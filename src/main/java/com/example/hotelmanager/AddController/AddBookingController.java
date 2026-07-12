package com.example.hotelmanager.AddController;

import com.example.hotelmanager.DatabaseAccess;
import com.example.hotelmanager.model.Guest;
import com.example.hotelmanager.model.HoaDon;
import com.example.hotelmanager.model.NhanVien;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class AddBookingController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    private TableView<HoaDon> tableviewhoadon;
    private Integer MaLP;
    private Integer MaLP1;
    private Guest guest;
    private LocalDate checkin, checkout;
    private LocalDate currentDate;
    public void setTableView(TableView<HoaDon> mtableviewhoadon) {
        this.tableviewhoadon = mtableviewhoadon;
    }
    @FXML
    private DialogPane dialogPane;
    @FXML
    private TabPane tabpane_booking;
    @FXML
    private Tab tab_khachhangVL,tab_khachhangTT;
    @FXML
    private TextField edt_tenkhVL, edt_cccdVL, edt_sdtVL, edt_diachiVL, edt_cccdTT;
    @FXML
    private Label tv_tenkhTT, tv_diachiTT, tv_sdtTT, tv_tongtienTT, tv_tongtienVL;
    @FXML
    private ComboBox<String> cbox_loaiphongVL, cbox_sophongVL, cbox_loaiphongTT, cbox_sophongTT;
    @FXML
    private DatePicker checkindateVL, checkoutdateVL, checkindateTT, checkoutdateTT;
    @FXML
    private Button btn_confirmVL, btn_confirmTT;
    @FXML
    void initialize(){
        cbox_loaiphongVL.setItems(dbAccess.getLoaiPhongList());
        cbox_loaiphongVL.setOnAction(event -> {
            String selectedLoaiPhong = cbox_loaiphongVL.getValue();
            if (selectedLoaiPhong != null) {
                MaLP = dbAccess.getMaLPByLoaiPhong(selectedLoaiPhong);
                if (MaLP != -1) {
                    cbox_sophongVL.setItems(dbAccess.getMaPhongByMaLP(MaLP));
                }
                if (checkin != null && checkout != null && MaLP != null){
                    settotalprice(MaLP, checkin, checkout);
                }
            }
        });
        cbox_loaiphongTT.setItems(dbAccess.getLoaiPhongList());
        cbox_loaiphongTT.setOnAction(event -> {
            String selectedLoaiPhong = cbox_loaiphongTT.getValue();
            if (selectedLoaiPhong != null) {
                MaLP1 = dbAccess.getMaLPByLoaiPhong(selectedLoaiPhong);
                if (MaLP1 != -1) {
                    cbox_sophongTT.setItems(dbAccess.getMaPhongByMaLP(MaLP1));
                }
                if (checkin != null && checkout != null && MaLP1!= null){
                    settotalpriceTT(MaLP1, checkin, checkout);
                }
            }
        });
        /////////////////////////////////////////////////////////////////////////////
        currentDate = LocalDate.now();
        checkindateVL.setValue(currentDate);
        checkin = checkindateVL.getValue();
        checkindateVL.setOnAction(event -> {
            checkin = checkindateVL.getValue();
            if (checkin == null || checkin.isBefore(currentDate)) {
                checkindateVL.setValue(currentDate);
                showAlert("Ngày không hợp lệ");
            }
            if (checkin != null && checkout != null && MaLP != null){
                settotalprice(MaLP, checkin, checkout);
            }
        });
        checkoutdateVL.setOnAction(event -> {
            checkout = checkoutdateVL.getValue();
            if (checkout == null || checkout.isBefore(checkindateVL.getValue())) {
                checkoutdateVL.setValue(null);
                showAlert("Ngày không hợp lệ");
            }
            if (checkin != null && checkout != null && MaLP != null){
                settotalprice(MaLP, checkin, checkout);
            }
        });
        cbox_sophongVL.setOnAction(event -> {
            if (checkin != null && checkout != null && MaLP != null){
                settotalprice(MaLP, checkin, checkout);
            }
        });
        ///////////////////////////////////////////////////////////////////////
        currentDate = LocalDate.now();
        checkindateTT.setValue(currentDate);
        checkin = checkindateTT.getValue();
        checkindateTT.setOnAction(event -> {
            checkin = checkindateTT.getValue();
            if (checkin == null || checkin.isBefore(currentDate)) {
                checkindateTT.setValue(currentDate);
                showAlert("Ngày không hợp lệ");
            }
            if (checkin != null && checkout != null && MaLP1 != null){
                settotalpriceTT(MaLP1, checkin, checkout);
            }
        });
        checkoutdateTT.setOnAction(event -> {
            checkout = checkoutdateTT.getValue();
            if (checkout == null || checkout.isBefore(checkindateTT.getValue())) {
                checkoutdateTT.setValue(null);
                showAlert("Ngày không hợp lệ");
            }
            if (checkin != null && checkout != null && MaLP1 != null){
                settotalpriceTT(MaLP1, checkin, checkout);
            }
        });
        cbox_sophongTT.setOnAction(event -> {
            if (checkin != null && checkout != null && MaLP1 != null){
                settotalpriceTT(MaLP1, checkin, checkout);
            }
        });
        ///////////////////////////////////////////////////////////////////////
        UnaryOperator<TextFormatter.Change> numberFilter = change -> {
            String newText = change.getControlNewText();
            if (Pattern.matches("\\d*", newText) && newText.length() <= 12) {
                return change;
            }
            return null;
        };
        TextFormatter<String> textFormatter = new TextFormatter<>(numberFilter);
        edt_cccdVL.setTextFormatter(textFormatter);
        TextFormatter<String> textFormatter2 = new TextFormatter<>(numberFilter);
        edt_cccdTT.setTextFormatter(textFormatter2);

        UnaryOperator<TextFormatter.Change> numberFilter1 = change -> {
            String newText = change.getControlNewText();
            if (Pattern.matches("\\d*", newText) && newText.length() <= 10) {
                return change;
            }
            return null;
        };
        TextFormatter<String> textFormatter1 = new TextFormatter<>(numberFilter1);
        edt_sdtVL.setTextFormatter(textFormatter1);
        edt_cccdVL.setOnKeyReleased(event -> {
            if (dbAccess.checkCCCDExists(edt_cccdVL.getText())) {
                showAlert("CCCD đã tồn tại trong cơ sở dữ liệu.");
                btn_confirmVL.setDisable(true);
            }else {
                btn_confirmVL.setDisable(false);
            }
        });

    }
    public void confirmVL(ActionEvent event) {
        String hoTen = edt_tenkhVL.getText();
        String cccd = edt_cccdVL.getText();
        String sdt = edt_sdtVL.getText();
        String diaChi = edt_diachiVL.getText();
        String loaiPhong = cbox_loaiphongVL.getValue();
        Integer soPhong = Integer.parseInt(cbox_sophongVL.getValue().substring(6));
        String checkIn = checkindateVL.getValue().toString();
        String checkOut = checkoutdateVL.getValue().toString();
        String currentdate = String.valueOf(currentDate);
        String tongTien = tv_tongtienVL.getText();
        if (hoTen.isEmpty() || cccd.isEmpty() || sdt.isEmpty() ||diaChi.isEmpty() ||loaiPhong.isEmpty() || cbox_sophongVL.getValue().isEmpty() || checkIn.isEmpty() || checkOut.isEmpty() || tongTien.isEmpty()){
            showAlert("Vui lòng điền đầy đủ thông tin.");
        }else {
            boolean success = dbAccess.addGuest(hoTen, diaChi, cccd, sdt, "Normal");
            if (success){
                int makh = dbAccess.getMaKHByCccd(cccd);
                boolean success1 = dbAccess.addHoaDon(makh, soPhong, checkIn, checkOut, currentdate, tongTien, "Chưa Thanh Toán");
                if (success1){
                    boolean roomStatusUpdated = dbAccess.updateRoomStatus(soPhong, "Đang Thuê");

                    if (roomStatusUpdated) {
                        tableviewhoadon.setItems(dbAccess.getHoaDonList());
                        closeDialog();
                        showAlert("Đặt phòng thành công");
                    } else {
                        showAlert("Cập nhật tình trạng phòng không thành công.");
                    }
                }
            }
        }
    }
    private void settotalprice(int selectedMaLP,LocalDate checkinDate, LocalDate checkoutDate) {
        System.out.println(selectedMaLP);
        int giaPhong = dbAccess.getGiaPhongByMaLP(selectedMaLP);
        System.out.println(giaPhong);
        int soNgayThue = calculateSoNgayThue(checkinDate, checkoutDate);
        int tongTien = giaPhong * soNgayThue;
        tv_tongtienVL.setText(tongTien + " VNĐ");
    }
    private void settotalpriceTT(int selectedMaLP,LocalDate checkinDate, LocalDate checkoutDate) {
        System.out.println(selectedMaLP);
        int giaPhong = dbAccess.getGiaPhongByMaLP(selectedMaLP);
        System.out.println(giaPhong);
        int soNgayThue = calculateSoNgayThue(checkinDate, checkoutDate);
        int tongTien = giaPhong * soNgayThue;
        tv_tongtienTT.setText(tongTien + " VNĐ");
    }
    private int calculateSoNgayThue(LocalDate checkinDate, LocalDate checkoutDate) {
        long soNgay = ChronoUnit.DAYS.between(checkinDate, checkoutDate);
        return (int) soNgay + 1;
    }
    public void cancelVL(ActionEvent event) {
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

    public void confirmTT(ActionEvent event) {
        String loaiPhong = cbox_loaiphongTT.getValue();
        Integer soPhong = Integer.parseInt(cbox_sophongTT.getValue().substring(6));
        String checkIn = checkindateTT.getValue().toString();
        String checkOut = checkoutdateTT.getValue().toString();
        String currentdate = String.valueOf(currentDate);
        String tongTien = tv_tongtienTT.getText();
        if (loaiPhong.isEmpty() || cbox_sophongTT.getValue().isEmpty() || checkIn.isEmpty() || checkOut.isEmpty() || tongTien.isEmpty()){
            showAlert("Vui lòng điền đầy đủ thông tin.");
        }else {
            int makh = dbAccess.getMaKHByCccd(edt_cccdTT.getText());
            boolean success1 = dbAccess.addHoaDon(makh, soPhong, checkIn, checkOut, currentdate, tongTien, "Chưa Thanh Toán");
            if (success1){
                boolean roomStatusUpdated = dbAccess.updateRoomStatus(soPhong, "Đang Thuê");

                if (roomStatusUpdated) {
                    tableviewhoadon.setItems(dbAccess.getHoaDonList());
                    closeDialog();
                    showAlert("Đặt phòng thành công");
                } else {
                    showAlert("Cập nhật tình trạng phòng không thành công.");
                }
            }
        }
    }

    public void cancelTT(ActionEvent event) {
        closeDialog();
    }

    public void btn_search(ActionEvent event) {
        if (dbAccess.checkCCCDExists(edt_cccdTT.getText())) {
            int makh = dbAccess.getMaKHByCccd(edt_cccdTT.getText());
            guest = dbAccess.getGuestByMaKH(makh);
            tv_tenkhTT.setText(guest.getHoTen());
            tv_diachiTT.setText(guest.getDiaChi());
            tv_sdtTT.setText(guest.getSdt());
        }else {
            showAlert("CCCD không tồn tại trong cơ sở dữ liệu.");
        }
    }
}
