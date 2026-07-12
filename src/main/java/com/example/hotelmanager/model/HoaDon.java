package com.example.hotelmanager.model;

public class HoaDon {
    private int MaHD;
    private int MaKH;
    private String HoTen;
    private int MaPH;
    private String Checkin;
    private String Checkout;
    private String NgayLapHD;
    private String TongTien;
    private String TinhTrangTT;

    public HoaDon(int maHD, String hoTen, int maPH, String checkin, String checkout, String ngayLapHD, String tongTien, String tinhTrangTT) {
        MaHD = maHD;
        HoTen = hoTen;
        MaPH = maPH;
        Checkin = checkin;
        Checkout = checkout;
        NgayLapHD = ngayLapHD;
        TongTien = tongTien;
        TinhTrangTT = tinhTrangTT;
    }

    public String getHoTen() {
        return HoTen;
    }

    public void setHoTen(String hoTen) {
        HoTen = hoTen;
    }

    public int getMaHD() {
        return MaHD;
    }

    public void setMaHD(int maHD) {
        MaHD = maHD;
    }

    public int getMaKH() {
        return MaKH;
    }

    public void setMaKH(int maKH) {
        MaKH = maKH;
    }

    public int getMaPH() {
        return MaPH;
    }

    public void setMaPH(int maPH) {
        MaPH = maPH;
    }

    public String getCheckin() {
        return Checkin;
    }

    public void setCheckin(String checkin) {
        Checkin = checkin;
    }

    public String getCheckout() {
        return Checkout;
    }

    public void setCheckout(String checkout) {
        Checkout = checkout;
    }

    public String getNgayLapHD() {
        return NgayLapHD;
    }

    public void setNgayLapHD(String ngayLapHD) {
        NgayLapHD = ngayLapHD;
    }

    public String getTongTien() {
        return TongTien;
    }

    public void setTongTien(String tongTien) {
        TongTien = tongTien;
    }

    public String getTinhTrangTT() {
        return TinhTrangTT;
    }

    public void setTinhTrangTT(String tinhTrangTT) {
        TinhTrangTT = tinhTrangTT;
    }
}
