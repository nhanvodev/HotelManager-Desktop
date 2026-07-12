package com.example.hotelmanager.model;

public class Guest {
    private int MaKH;
    private String HoTen;
    private String DiaChi;
    private String Cccd;
    private String Sdt;
    private String Action;

    public Guest(int maKH, String hoTen, String diaChi, String cccd, String sdt, String action) {
        MaKH = maKH;
        HoTen = hoTen;
        DiaChi = diaChi;
        Cccd = cccd;
        Sdt = sdt;
        Action = action;
    }

    public int getMaKH() {
        return MaKH;
    }

    public void setMaKH(int maKH) {
        MaKH = maKH;
    }

    public String getHoTen() {
        return HoTen;
    }

    public void setHoTen(String hoTen) {
        HoTen = hoTen;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String diaChi) {
        DiaChi = diaChi;
    }

    public String getCccd() {
        return Cccd;
    }

    public void setCccd(String cccd) {
        Cccd = cccd;
    }

    public String getSdt() {
        return Sdt;
    }

    public void setSdt(String sdt) {
        Sdt = sdt;
    }

    public String getAction() {
        return Action;
    }

    public void setAction(String action) {
        Action = action;
    }
}
