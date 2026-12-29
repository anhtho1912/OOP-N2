package com.example;

public class bai11 {
    // 1. Thuộc tính private
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    // 2. Constructor mặc định
    public bai11() {
        this.maSanPham = "";
        this.tenSanPham = "";
        this.donGia = 0.0;
        this.soLuongTonKho = 0;
    }

    // Constructor đầy đủ tham số (gọi qua setter để áp dụng kiểm tra điều kiện)
    public bai11(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
     this.donGia = donGia;
this.soLuongTonKho = soLuongTonKho ;}


    // 3. Getter & Setter
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    // Điều kiện: giá phải lớn hơn 0
    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Loi: Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    // Điều kiện: số lượng không được nhỏ hơn 0
    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("Loi: So luong ton kho khong duoc nho hon 0!");
        }
    }

    // 4. Phương thức tính tổng giá trị tồn kho
    public double tinhTongGiaTriTonKho() {
        return this.donGia * this.soLuongTonKho;
    }

    // 5. Phương thức bán hàng
    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("Loi: So luong ban phai lon hon 0!");
            return;
        }

        if (soLuongBan <= this.soLuongTonKho) {
            this.soLuongTonKho -= soLuongBan;
            System.out.println("Ban thanh cong " + soLuongBan + " san pham. Ton kho con: " + this.soLuongTonKho);
        } else {
            System.out.println("Het hang! Khong du so luong ton kho (con " + this.soLuongTonKho + ").");
        }
    }

    // Hàm main chạy thử
    public static void main(String[] args) {
       bai11 sp = new bai11("SP01", "Ban phim co", 850000, 10);
        System.out.println("Tong gia tri: " + sp.tinhTongGiaTriTonKho());
        sp.banHang(4);
        sp.banHang(8);
        sp.setDonGia(-500);
        sp.setSoLuongTonKho(-1);
        System.out.println("Tong gia tri hien tai: " + sp.tinhTongGiaTriTonKho());
    }
}



