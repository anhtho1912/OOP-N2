/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class bai12 {
   


    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    // Ham khoi tao mac dinh
    public bai12() {
    }

    // Ham khoi tao 2 tham so
    public bai12(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        }
    }

    // Tinh chu vi
    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    // Tinh dien tich
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    // Kiem tra hinh vuong
    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        double dai = sc.nextDouble();

        System.out.print("Nhap chieu rong: ");
        double rong = sc.nextDouble();

    bai12 hcn = new bai12(dai, rong);

        System.out.println("Chu vi: " + hcn.tinhChuVi());
        System.out.println("Dien tich: " + hcn.tinhDienTich());

        if (hcn.kiemTraHinhVuong()) {
            System.out.println("La hinh vuong");
        } else {
            System.out.println("Khong phai hinh vuong");
        }

        sc.close();
    }
}


