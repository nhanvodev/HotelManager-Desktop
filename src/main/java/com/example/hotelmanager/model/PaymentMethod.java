package com.example.hotelmanager.model;

public class PaymentMethod {
    private int MaPttt;
    private String Pttt;
    private String TinhTrang;

    public PaymentMethod(int maPttt, String pttt, String tinhTrang) {
        MaPttt = maPttt;
        Pttt = pttt;
        TinhTrang = tinhTrang;
    }

    public int getMaPttt() {
        return MaPttt;
    }

    public void setMaPttt(int maPttt) {
        MaPttt = maPttt;
    }

    public String getPttt() {
        return Pttt;
    }

    public void setPttt(String pttt) {
        Pttt = pttt;
    }

    public String getTinhTrang() {
        return TinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        TinhTrang = tinhTrang;
    }
}
