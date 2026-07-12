package com.example.hotelmanager.model;

public class RoomType {
    private int MaLP;
    private String LoaiPhong;
    private int GiaPhong;

    public RoomType(int maLP, String loaiPhong, int giaPhong) {
        MaLP = maLP;
        LoaiPhong = loaiPhong;
        GiaPhong = giaPhong;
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
}
