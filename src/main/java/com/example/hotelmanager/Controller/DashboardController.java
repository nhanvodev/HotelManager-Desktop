package com.example.hotelmanager.Controller;

import com.example.hotelmanager.DatabaseAccess;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.util.List;

public class DashboardController {
    private DatabaseAccess dbAccess = new DatabaseAccess();
    @FXML
    private Label tv_soluongHD, tv_doanhthu, tv_soluongphong, tv_soluongKH;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    void initialize(){
        tv_soluongKH.setText(""+dbAccess.getGuestCount());
        tv_soluongHD.setText(""+dbAccess.getHoaDonCount());
        tv_doanhthu.setText(""+dbAccess.calculateTotalRevenue());
        tv_soluongphong.setText(""+dbAccess.getPhongCount());

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        // Gọi phương thức của DatabaseAccess để lấy danh sách doanh thu theo tháng
        List<Double> monthlyRevenues = dbAccess.getMonthlyRevenues();

        // Điền dữ liệu vào Series
        for (int i = 0; i < monthlyRevenues.size(); i++) {
            series.getData().add(new XYChart.Data<>("Tháng " + (i + 1), monthlyRevenues.get(i)));
        }

        // Đặt tên cho series
        series.setName("Doanh Thu Theo Tháng");

        // Thêm series vào biểu đồ
        barChart.getData().add(series);
    }

}
