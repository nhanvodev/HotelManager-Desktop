package com.example.hotelmanager.model;

public class ChucVu {
    private int MaCV;
    private String TenCV;
    private int SoLuongNV;

    public ChucVu(int maCV, String tenCV, int soLuongNV) {
        MaCV = maCV;
        TenCV = tenCV;
        SoLuongNV = soLuongNV;
    }

    public ChucVu(int maCV, String tenCV) {
        MaCV = maCV;
        TenCV = tenCV;
    }

    public int getSoLuongNV() {
        return SoLuongNV;
    }

    public void setSoLuongNV(int soLuongNV) {
        SoLuongNV = soLuongNV;
    }

    public int getMaCV() {
        return MaCV;
    }

    public void setMaCV(int maCV) {
        MaCV = maCV;
    }

    public String getTenCV() {
        return TenCV;
    }

    public void setTenCV(String tenCV) {
        TenCV = tenCV;
    }
}
