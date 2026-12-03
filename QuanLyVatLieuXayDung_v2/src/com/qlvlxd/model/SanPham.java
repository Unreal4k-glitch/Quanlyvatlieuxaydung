
package com.qlvlxd.model;

import java.math.BigDecimal;

public class SanPham {

    private int maSanPham;
    private String tenSanPham;
    private String danhMuc;
    private String donViTinh;
    private BigDecimal giaBan;
    private String moTa;
    private String hinhAnh;

    public SanPham(int maSanPham, String tenSanPham,
                   String danhMuc, String donViTinh,
                   BigDecimal giaBan, String moTa,
                   String hinhAnh) {

        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.danhMuc = danhMuc;
        this.donViTinh = donViTinh;
        this.giaBan = giaBan;
        this.moTa = moTa;
        this.hinhAnh = hinhAnh;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public String getDanhMuc() {
        return danhMuc;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public BigDecimal getGiaBan() {
        return giaBan;
    }

    public String getMoTa() {
        return moTa;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }
}
