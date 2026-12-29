/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
  import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class bai13 {
    


    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    // Ham khoi tao
    public bai13(String maNhanVien, String hoTen,
                    double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    // Getter va Setter ma nhan vien
    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    // Getter va Setter ho ten
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter va Setter luong co ban
    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        }
    }

    // Getter va Setter so ngay cong
    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        }
    }

    // Tinh luong thuc linh
    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26;
    }

    // Hien thi thong tin
    public void hienThi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma nhan vien: ");
        String ma = sc.nextLine();

        System.out.print("Nhap ho ten: ");
        String ten = sc.nextLine();

        System.out.print("Nhap luong co ban: ");
        double luong = sc.nextDouble();

        System.out.print("Nhap so ngay cong: ");
        int ngay = sc.nextInt();

        bai13 nv = new bai13(ma, ten, luong, ngay);

        nv.hienThi();

        sc.close();
    }
}


