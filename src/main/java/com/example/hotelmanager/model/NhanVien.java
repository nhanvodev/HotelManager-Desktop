package com.example.hotelmanager.model;

public class NhanVien {
    private int MaNV;
    private int MaCV;
    private String TenCV;
    private String TenNV;
    private String Email;
    private String SDT;
    private String GioiTinh;
    private String Password;
    public NhanVien(int maNV, int maCV, String tenCV, String tenNV, String email, String SDT, String gioiTinh, String password) {
        MaNV = maNV;
        MaCV = maCV;
        TenCV = tenCV;
        TenNV = tenNV;
        Email = email;
        this.SDT = SDT;
        GioiTinh = gioiTinh;
        Password = password;
    }
    public NhanVien(int maNV, int maCV, String tenNV, String email, String SDT, String gioiTinh, String password) {
        MaNV = maNV;
        MaCV = maCV;
        TenNV = tenNV;
        Email = email;
        this.SDT = SDT;
        GioiTinh = gioiTinh;
        Password = password;
    }
    public NhanVien(int maCV, String tenNV, String email, String SDT, String gioiTinh, String password) {
        MaCV = maCV;
        TenNV = tenNV;
        Email = email;
        this.SDT = SDT;
        GioiTinh = gioiTinh;
        Password = password;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getTenCV() {
        return TenCV;
    }

    public void setTenCV(String tenCV) {
        TenCV = tenCV;
    }

    public int getMaNV() {
        return MaNV;
    }

    public void setMaNV(int maNV) {
        MaNV = maNV;
    }

    public int getMaCV() {
        return MaCV;
    }

    public void setMaCV(int maCV) {
        MaCV = maCV;
    }

    public String getTenNV() {
        return TenNV;
    }

    public void setTenNV(String tenNV) {
        TenNV = tenNV;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        GioiTinh = gioiTinh;
    }
}
