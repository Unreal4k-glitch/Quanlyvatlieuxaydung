
package com.qlvlxd.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDon {

    private int maChiTietHD;
    private int maHoaDon;
    private int maSanPham;
    private int soLuong;
    private BigDecimal donGiaBan;
    private BigDecimal thanhTien;

    public ChiTietHoaDon() {
    }

    public int getMaChiTietHD() {
        return maChiTietHD;
    }

    public void setMaChiTietHD(int maChiTietHD) {
        this.maChiTietHD = maChiTietHD;
    }

    public int getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(int maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(int maSanPham) {
        this.maSanPham = maSanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getDonGiaBan() {
        return donGiaBan;
    }

    public void setDonGiaBan(BigDecimal donGiaBan) {
        this.donGiaBan = donGiaBan;
    }

    public BigDecimal getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(BigDecimal thanhTien) {
        this.thanhTien = thanhTien;
    }
}
