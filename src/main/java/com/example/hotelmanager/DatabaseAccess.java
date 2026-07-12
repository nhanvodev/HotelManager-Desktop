package com.example.hotelmanager;

import com.example.hotelmanager.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class DatabaseAccess {
    private Connection conn =null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

    public DatabaseAccess() {
        connect();
    }
    private void connect() {
        try {
            URL dbResource = MainApplication.class.getResource("/database/hotelmanagerv2.db");
            if (dbResource == null) {
                throw new IllegalArgumentException("File not found!");
            }
            String url = "jdbc:sqlite:" + new File(dbResource.toURI()).getAbsolutePath();
            conn = DriverManager.getConnection(url);
            System.out.println("Connection to SQLite has been established.");

        } catch (SQLException | URISyntaxException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
    }
    //////////////////////////////////////////////////////////////////////////////////////////////
    public boolean checkCredentials(String username, String password) {
        String sql = "SELECT * FROM QuanLy WHERE QLName = ? and QLPass = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public ObservableList<RoomType> getRoomTypeList() {
        ObservableList<RoomType> roomTypesList = FXCollections.observableArrayList();

        String sql = "SELECT * FROM RoomType";
        try {
             pstmt = conn.prepareStatement(sql);
             rs = pstmt.executeQuery();
            while (rs.next()) {
                RoomType roomType = new RoomType(
                        rs.getInt("MaLP"),
                        rs.getString("LoaiPhong"),
                        rs.getInt("GiaPhong")
                );
                roomTypesList.add(roomType);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return roomTypesList;
    }
    public ObservableList<String> getLoaiPhongList() {
        ObservableList<String> loaiPhongList = FXCollections.observableArrayList();

        String sql = "SELECT LoaiPhong FROM RoomType";

        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String loaiPhong = rs.getString("LoaiPhong");
                loaiPhongList.add(loaiPhong);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }

        return loaiPhongList;
    }
    public int getGiaPhongByLoaiPhong(String loaiphong) {
        int giaphong = 0;

        String sql = "SELECT GiaPhong FROM RoomType WHERE LoaiPhong = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, loaiphong);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                giaphong = rs.getInt("GiaPhong");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return giaphong;
    }
    public RoomType getRoomTypeByMaLP(int MaLP){
        RoomType roomType = null;
        String sql = "SELECT * FROM RoomType Where MaLP = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaLP);
            rs = pstmt.executeQuery();
            while (rs.next()) {
               roomType = new RoomType(
                        rs.getInt("MaLP"),
                        rs.getString("LoaiPhong"),
                        rs.getInt("GiaPhong")
                );
                return roomType;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return roomType;
    }
    public int getMaLPByLoaiPhong(String loaiPhong) {
        String sql = "SELECT MaLP FROM RoomType WHERE LoaiPhong = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, loaiPhong);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("MaLP");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return -1;
    }
    public boolean addRoomType(String loaiPhong, int giaPhong) {
        String sql = "INSERT INTO RoomType (LoaiPhong, GiaPhong) VALUES (?, ?)";

        try {
             pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, loaiPhong);
            pstmt.setInt(2, giaPhong);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add room type");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public boolean updateRoomType(int sophong, String loaiphong, int giaphong) {
        String sql = "UPDATE RoomType SET LoaiPhong = ?, GiaPhong = ? WHERE MaLP = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, loaiphong);
            pstmt.setInt(2, giaphong);
            pstmt.setInt(3, sophong);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update room type");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public boolean deleteRoomType(int MaLP) {
        String sql = "DELETE FROM RoomType WHERE MaLP = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaLP);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the roomtype:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public ObservableList<Rooms> getRoomsList() {
        ObservableList<Rooms> roomslist = FXCollections.observableArrayList();

        String sql = "SELECT Rooms.MaPH, Rooms.MaLP, RoomType.LoaiPhong, RoomType.GiaPhong, Rooms.TinhTrang " +
                "FROM Rooms INNER JOIN RoomType ON Rooms.MaLP = RoomType.MaLP";
        try {
            pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Rooms room = new Rooms(
                        rs.getInt("MaPH"),
                        rs.getInt("MaLP"),
                        rs.getString("LoaiPhong"),
                        rs.getInt("GiaPhong"),
                        rs.getString("TinhTrang")
                );
                roomslist.add(room);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return roomslist;
    }
    public boolean addRoom(Rooms rooms) {
        String sql = "INSERT INTO Rooms (MaLP, TinhTrang) VALUES (?, ?)";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, rooms.getMaLP());
            pstmt.setString(2, rooms.getTinhTrang());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add the room:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public boolean updateRoom(int MaPH, int MaLP, String tinhtrang) {
        String sql = "UPDATE Rooms SET MaLP = ?, TinhTrang = ? WHERE MaPH = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaLP);
            pstmt.setString(2, tinhtrang);
            pstmt.setInt(3, MaPH);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update room ");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public Rooms getRoomByMaPH(int MaPH) {
        Rooms rooms = null;
        String sql = "SELECT Rooms.MaPH, Rooms.MaLP, RoomType.LoaiPhong, RoomType.GiaPhong, Rooms.TinhTrang " +
                "FROM Rooms INNER JOIN RoomType ON Rooms.MaLP = RoomType.MaLP WHERE Rooms.MaPH = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaPH);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                rooms = new Rooms(
                        rs.getInt("MaPH"),
                        rs.getInt("MaLP"),
                        rs.getString("LoaiPhong"),
                        rs.getInt("GiaPhong"),
                        rs.getString("TinhTrang")
                );
                return rooms;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return rooms;
    }
    public boolean deleteRoom(int MaPH) {
        String sql = "DELETE FROM Rooms WHERE MaPH = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaPH);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the room:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public ObservableList<PaymentMethod> getPaymentMethodList() {
        ObservableList<PaymentMethod> paymentMethodslist = FXCollections.observableArrayList();

        String sql = "SELECT * FROM PaymentMethod";
        try {
            pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PaymentMethod paymentMethod = new PaymentMethod(
                        rs.getInt("MaPttt"),
                        rs.getString("Pttt"),
                        rs.getString("TinhTrang")
                );
                paymentMethodslist.add(paymentMethod);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return paymentMethodslist;
    }
    public boolean deletePaymentMethod(int MaPttt) {
        String sql = "DELETE FROM PaymentMethod WHERE MaPttt = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaPttt);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the room:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public boolean addPaymentMethod(String paymentmethod, String tinhtrang) {
        String sql = "INSERT INTO PaymentMethod (Pttt, TinhTrang) VALUES (?, ?)";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, paymentmethod);
            pstmt.setString(2, tinhtrang);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add the room:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public PaymentMethod getPaymentMethodByMaPttt(int MaPttt){
        PaymentMethod paymentMethod = null;
        String sql = "SELECT * FROM PaymentMethod Where MaPttt = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaPttt);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                paymentMethod = new PaymentMethod(
                        rs.getInt("MaPttt"),
                        rs.getString("Pttt"),
                        rs.getString("TinhTrang")
                );
                return paymentMethod;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return paymentMethod;
    }
    public boolean updatePaymentMethod(int MaPttt, String Pttt, String TinhTrang) {
        String sql = "UPDATE PaymentMethod SET Pttt = ?, TinhTrang = ? WHERE MaPttt = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, Pttt);
            pstmt.setString(2, TinhTrang);
            pstmt.setInt(3, MaPttt);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update paymentmethod");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public ObservableList<Guest> getGuestList() {
        ObservableList<Guest> guestslist = FXCollections.observableArrayList();

        String sql = "SELECT * FROM Guest";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Guest guest = new Guest(
                        rs.getInt("MaKH"),
                        rs.getString("HoTen"),
                        rs.getString("DiaChi"),
                        rs.getString("Cccd"),
                        rs.getString("Sdt"),
                        rs.getString("Action")
                );
                guestslist.add(guest);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return guestslist;
    }
    public int getGuestCount() {
        String sql = "SELECT COUNT(*) FROM Guest";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to get guest count");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return 0;
    }
    public int getVipGuestCount() {
        String sql = "SELECT COUNT(*) FROM Guest WHERE Action = 'Vip'";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to get Vip guest count");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return 0;
    }
    public boolean addGuest(String hoten, String diachi, String cccd, String sdt, String action) {
        String sql = "INSERT INTO Guest (HoTen, DiaChi, Cccd, Sdt, Action) VALUES (?, ?,?,?,?)";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, hoten);
            pstmt.setString(2, diachi);
            pstmt.setString(3, cccd);
            pstmt.setString(4, sdt);
            pstmt.setString(5, action);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add guest");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public boolean deleteGuest(int MaKH) {
        String sql = "DELETE FROM Guest WHERE MaKH = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaKH);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the Guest:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public Guest getGuestByMaKH(int MaKH){
        Guest guest = null;
        String sql = "SELECT * FROM Guest Where MaKH = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaKH);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                guest = new Guest(
                        rs.getInt("MaKH"),
                        rs.getString("HoTen"),
                        rs.getString("DiaChi"),
                        rs.getString("Cccd"),
                        rs.getString("Sdt"),
                        rs.getString("Action")
                );
                return guest;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return guest;
    }
    public Integer getMaKHByCccd(String cccd) {
        Integer makh = null;
        String sql = "SELECT MaKH FROM Guest WHERE Cccd = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, cccd);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                makh = rs.getInt("MaKH");
            }
            return makh;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return makh;
    }
    public boolean updateGuest(int MaKH, String hoten, String diachi, String cccd, String sdt, String action) {
        String sql = "UPDATE Guest SET HoTen = ?, DiaChi = ?, Cccd = ?, Sdt = ?, Action = ? WHERE MaKH = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, hoten);
            pstmt.setString(2, diachi);
            pstmt.setString(3, cccd);
            pstmt.setString(4, sdt);
            pstmt.setString(5, action);
            pstmt.setInt(6, MaKH);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update guest");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public ObservableList<ChucVu> getChucVuList() {
        ObservableList<ChucVu> chucVuList = FXCollections.observableArrayList();

        String sql = "SELECT ChucVu.MaCV, ChucVu.TenCV, COUNT(NhanVien.MaNV) AS SoLuongNV " +
                "FROM ChucVu LEFT JOIN NhanVien ON ChucVu.MaCV = NhanVien.MaCV " +
                "GROUP BY ChucVu.MaCV, ChucVu.TenCV";

        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ChucVu chucVu = new ChucVu(
                        rs.getInt("MaCV"),
                        rs.getString("TenCV"),
                        rs.getInt("SoLuongNV")
                );
                chucVuList.add(chucVu);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return chucVuList;
    }
    public boolean deleteChucVu(int MaCV) {
        String sql = "DELETE FROM ChucVu WHERE MaCV = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaCV);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the ChucVu:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public boolean addChucVu(String chucvu) {
        String sql = "INSERT INTO ChucVu (TenCV) VALUES (?)";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, chucvu);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add ChucVu");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public ChucVu getChucVuByMaCV(int MaCV){
        ChucVu chucVu = null;
        String sql = "SELECT * FROM ChucVu Where MaCV = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaCV);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                chucVu = new ChucVu(
                        rs.getInt("MaCV"),
                        rs.getString("TenCV")
                );
                return chucVu;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return chucVu;
    }
    public boolean updateChucVu(int macv, String chucvu) {
        String sql = "UPDATE ChucVu SET TenCV = ? WHERE MaCV = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, chucvu);
            pstmt.setInt(2, macv);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update Chuc Vu");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public ObservableList<NhanVien> getEmployeeList() {
        ObservableList<NhanVien> nhanVienslist = FXCollections.observableArrayList();

        String sql = "SELECT NhanVien.MaNV, NhanVien.MaCV, ChucVu.TenCV, NhanVien.TenNV, NhanVien.Email, NhanVien.SDT, NhanVien.GioiTinh, NhanVien.Password " +
                "FROM NhanVien INNER JOIN ChucVu ON NhanVien.MaCV = ChucVu.MaCV";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                NhanVien nhanVien = new NhanVien(
                        rs.getInt("MaNV"),
                        rs.getInt("MaCV"),
                        rs.getString("TenCV"),
                        rs.getString("TenNV"),
                        rs.getString("Email"),
                        rs.getString("SDT"),
                        rs.getString("GioiTinh"),
                        rs.getString("Password")
                );
                nhanVienslist.add(nhanVien);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return nhanVienslist;
    }
    public boolean deleteEmployee(int MaNV) {
        String sql = "DELETE FROM NhanVien WHERE MaNV = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaNV);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to delete the Employee:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return false;
    }
    public ObservableList<String> getTenCVList() {
        ObservableList<String> chucvulist = FXCollections.observableArrayList();

        String sql = "SELECT TenCV FROM ChucVU";

        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String chucvu = rs.getString("TenCV");
                chucvulist.add(chucvu);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }

        return chucvulist;
    }
    public int getMaCVByTenCV(String TenCV) {
        String sql = "SELECT MaCV FROM ChucVu WHERE TenCV = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, TenCV);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("MaCV");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return -1;
    }
    public boolean addEmployee(NhanVien nhanVien) {
        String sql = "INSERT INTO NhanVien (MaCV, TenNV, Email, SDT, GioiTinh, Password) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, nhanVien.getMaCV());
            pstmt.setString(2, nhanVien.getTenNV());
            pstmt.setString(3, nhanVien.getEmail());
            pstmt.setString(4, nhanVien.getSDT());
            pstmt.setString(5, nhanVien.getGioiTinh());
            pstmt.setString(6, nhanVien.getPassword());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to add employee:");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }
        }
        return false;
    }
    public NhanVien getEmployeeByMaNV(int MaNV) {
        NhanVien nhanVien = null;
        String sql = "SELECT NhanVien.MaNV, NhanVien.MaCV, ChucVu.TenCV, NhanVien.TenNV, NhanVien.Email, NhanVien.SDT, NhanVien.GioiTinh, NhanVien.Password " +
                "FROM NhanVien INNER JOIN ChucVu ON NhanVien.MaCV = ChucVu.MaCV Where NhanVien.MaNV = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaNV);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                nhanVien = new NhanVien(
                        rs.getInt("MaNV"),
                        rs.getInt("MaCV"),
                        rs.getString("TenCV"),
                        rs.getString("TenNV"),
                        rs.getString("Email"),
                        rs.getString("SDT"),
                        rs.getString("GioiTinh"),
                        rs.getString("Password")
                );
                return nhanVien;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return nhanVien;
    }
    public boolean updateEmployee(NhanVien nhanVien) {
        String sql = "UPDATE NhanVien SET MaCV = ?, TenNV = ?, Email = ?, SDT = ?, GioiTinh = ?, Password = ? WHERE MaNV = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, nhanVien.getMaCV());
            pstmt.setString(2, nhanVien.getTenNV());
            pstmt.setString(3, nhanVien.getEmail());
            pstmt.setString(4, nhanVien.getSDT());
            pstmt.setString(5, nhanVien.getGioiTinh());
            pstmt.setString(6, nhanVien.getPassword());
            pstmt.setInt(7, nhanVien.getMaNV());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to update employee ");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        return false;
    }
    public ObservableList<HoaDon> getHoaDonList() {
        ObservableList<HoaDon> hoaDonslist = FXCollections.observableArrayList();

        String sql = "SELECT HoaDon.MaHD, Guest.HoTen, HoaDon.MaPH, HoaDon.Checkin, HoaDon.Checkout, HoaDon.NgayLapHD, HoaDon.TongTien, HoaDon.TinhTrangTT " +
                "FROM HoaDon INNER JOIN Guest ON HoaDon.MaKH = Guest.MaKH";

        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                HoaDon hoaDon = new HoaDon(
                        rs.getInt("MaHD"),
                        rs.getString("HoTen"),
                        rs.getInt("MaPH"),
                        rs.getString("Checkin"),
                        rs.getString("Checkout"),
                        rs.getString("NgayLapHD"),
                        rs.getString("TongTien"),
                        rs.getString("TinhTrangTT")
                );
                hoaDonslist.add(hoaDon);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return hoaDonslist;
    }
    public ObservableList<String> getMaPhongByMaLP(int MaLP) {
        ObservableList<String> maPhongList = FXCollections.observableArrayList();

        String sql = "SELECT MaPH FROM Rooms WHERE MaLP = ? AND TinhTrang = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, MaLP);
            pstmt.setString(2, "Đang Trống");
            rs = pstmt.executeQuery();

            while (rs.next()) {
                int maPhong = rs.getInt("MaPH");
                maPhongList.add("Phòng " + maPhong);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
            }

            return maPhongList;
        }
    }
    public int getGiaPhongByMaLP(int selectedMaLP) {
        String sql = "SELECT GiaPhong FROM RoomType WHERE MaLP = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, selectedMaLP);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("GiaPhong");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to get the room price:");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }
    public boolean checkCCCDExists(String cccd) {
        String sql = "SELECT COUNT(*) FROM Guest WHERE CCCD = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, cccd);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                int count = rs.getInt(1);
                return count > 0; // Return true if count is greater than 0, meaning CCCD exists
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while checking CCCD existence:");
            e.printStackTrace();
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false; // Return false by default if an error occurs
    }
    public boolean addHoaDon(int maKH, int maPhong, String checkin, String checkout, String ngayLapHD, String tongTien, String tinhTrangTT) {
        String sql = "INSERT INTO HoaDon (MaKH, MaPH, Checkin, Checkout, NgayLapHD, TongTien, TinhTrangTT) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, maKH);
            pstmt.setInt(2, maPhong);
            pstmt.setString(3, checkin.toString());
            pstmt.setString(4, checkout.toString());
            pstmt.setString(5, ngayLapHD);
            pstmt.setString(6, tongTien);
            pstmt.setString(7, tinhTrangTT);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public boolean updateRoomStatus(int roomNumber, String newStatus) {
        String sql = "UPDATE Rooms SET TinhTrang = ? WHERE MaPH = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, roomNumber);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public boolean updateHoaDonStatus(int maHD, String newStatus) {
        String sql = "UPDATE HoaDon SET TinhTrangTT = ? WHERE MaHD = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, maHD);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }finally {
            try {
                rs.close();
                pstmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public ObservableList<HoaDon> getLastHoaDonList(String tinhtrang) {
        ObservableList<HoaDon> hoaDonslist = FXCollections.observableArrayList();

        String sql = "SELECT HoaDon.MaHD, Guest.HoTen, HoaDon.MaPH, HoaDon.Checkin, HoaDon.Checkout, HoaDon.NgayLapHD, HoaDon.TongTien, HoaDon.TinhTrangTT " +
                "FROM HoaDon INNER JOIN Guest ON HoaDon.MaKH = Guest.MaKH where HoaDon.TinhTrangTT = ?" ;

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, tinhtrang);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                HoaDon hoaDon = new HoaDon(
                        rs.getInt("MaHD"),
                        rs.getString("HoTen"),
                        rs.getInt("MaPH"),
                        rs.getString("Checkin"),
                        rs.getString("Checkout"),
                        rs.getString("NgayLapHD"),
                        rs.getString("TongTien"),
                        rs.getString("TinhTrangTT")
                );
                hoaDonslist.add(hoaDon);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return hoaDonslist;
    }
    public int getHoaDonCount() {
        String sql = "SELECT COUNT(*) FROM HoaDOn";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to get hoadon count");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return 0;
    }
    public int calculateTotalRevenue() {
        int totalRevenue = 0;
        String sql = "SELECT SUM(TongTien) AS TotalRevenue FROM HoaDon WHERE TinhTrangTT = 'Đã Thanh Toán'";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                totalRevenue = rs.getInt("TotalRevenue");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }

        return totalRevenue;
    }
    public int getPhongCount() {
        String sql = "SELECT COUNT(*) FROM Rooms";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("An error occurred while trying to get room count");
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return 0;
    }
    public ObservableList<Double> getMonthlyRevenues() {
        ObservableList<Double> monthlyRevenues = FXCollections.observableArrayList();

        String sql = "SELECT strftime('%m', NgayLapHD) AS Month, SUM(TongTien) AS MonthlyRevenue " +
                "FROM HoaDon " +
                "WHERE TinhTrangTT = 'Đã Thanh Toán' " +
                "GROUP BY Month";

        try{
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            int currentMonth = 1;
            while (rs.next()) {
                int month = rs.getInt("Month");
                double monthlyRevenue = rs.getDouble("MonthlyRevenue");

                while (currentMonth < month) {
                    monthlyRevenues.add(0.0); // Thêm giá trị 0 cho các tháng không có dữ liệu
                    currentMonth++;
                }

                monthlyRevenues.add(monthlyRevenue);
                currentMonth++;
            }

            // Đảm bảo đủ 12 tháng
            while (currentMonth <= 12) {
                monthlyRevenues.add(0.0); // Thêm giá trị 0 cho các tháng không có dữ liệu
                currentMonth++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return monthlyRevenues;
    }
    public ObservableList<HoaDon> getHoaDonBYMaHD(int maHD) {
        ObservableList<HoaDon> hoaDonslist = FXCollections.observableArrayList();

        String sql = "SELECT HoaDon.MaHD, Guest.HoTen, HoaDon.MaPH, HoaDon.Checkin, HoaDon.Checkout, HoaDon.NgayLapHD, HoaDon.TongTien, HoaDon.TinhTrangTT " +
                "FROM HoaDon INNER JOIN Guest ON HoaDon.MaKH = Guest.MaKH where HoaDon.MaHD = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, maHD);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                HoaDon hoaDon = new HoaDon(
                        rs.getInt("MaHD"),
                        rs.getString("HoTen"),
                        rs.getInt("MaPH"),
                        rs.getString("Checkin"),
                        rs.getString("Checkout"),
                        rs.getString("NgayLapHD"),
                        rs.getString("TongTien"),
                        rs.getString("TinhTrangTT")
                );
                hoaDonslist.add(hoaDon);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return hoaDonslist;
    }
    public ObservableList<HoaDon> getHoaDonBYTinhTrang(String tinhtrang) {
        ObservableList<HoaDon> hoaDonslist = FXCollections.observableArrayList();

        String sql = "SELECT HoaDon.MaHD, Guest.HoTen, HoaDon.MaPH, HoaDon.Checkin, HoaDon.Checkout, HoaDon.NgayLapHD, HoaDon.TongTien, HoaDon.TinhTrangTT " +
                "FROM HoaDon INNER JOIN Guest ON HoaDon.MaKH = Guest.MaKH where HoaDon.TinhTrangTT = ?";

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, tinhtrang);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                HoaDon hoaDon = new HoaDon(
                        rs.getInt("MaHD"),
                        rs.getString("HoTen"),
                        rs.getInt("MaPH"),
                        rs.getString("Checkin"),
                        rs.getString("Checkout"),
                        rs.getString("NgayLapHD"),
                        rs.getString("TongTien"),
                        rs.getString("TinhTrangTT")
                );
                hoaDonslist.add(hoaDon);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }finally {
            try {
                rs.close();
                pstmt.close();
            }catch (Exception e){
            }
        }
        return hoaDonslist;
    }
}
