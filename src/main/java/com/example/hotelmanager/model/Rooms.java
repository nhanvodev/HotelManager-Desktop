package com.example.hotelmanager.model;

public class Rooms {
    private int MaPH;
    private int MaLP;
    private String LoaiPhong;
    private int GiaPhong;
    private String TinhTrang;

    public Rooms(int maPH, int maLP, String loaiPhong, int giaPhong, String tinhTrang) {
        MaPH = maPH;
        MaLP = maLP;
        LoaiPhong = loaiPhong;
        GiaPhong = giaPhong;
        TinhTrang = tinhTrang;
    }
    public Rooms(int maLP, String tinhTrang) {
        MaLP = maLP;
        TinhTrang = tinhTrang;
    }

    public int getMaPH() {
        return MaPH;
    }

    public void setMaPH(int maPH) {
        MaPH = maPH;
    }

    public int getMaLP() {
        return MaLP;
    }

    public void setMaLP(int maLP) {
        MaLP = maLP;
    }

    public String getLoaiPhong() {
        return LoaiPhong;
    }

    public void setLoaiPhong(String loaiPhong) {
        LoaiPhong = loaiPhong;
    }

    public int getGiaPhong() {
        return GiaPhong;
    }

    public void setGiaPhong(int giaPhong) {
        GiaPhong = giaPhong;
    }

    public String getTinhTrang() {
        return TinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        TinhTrang = tinhTrang;
    }
}
