/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class baiso2 {



    // Khai báo thuộc tính
    String hoTen;
    String cccd;

    // Constructor mặc định (không tham số)
    public baiso2() {
        this.hoTen = "";
        this.cccd = "";
    }

    // Constructor có tham số
    public baiso2(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    // Phương thức nhập thông tin
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap so CCCD: ");
        this.cccd = sc.nextLine();
    }

    // Phương thức xuất thông tin
    public void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("CCCD: " + this.cccd);
    }

    // Hàm main để chạy thử
    public static void main(String[] args) {
        baiso2 b2 = new baiso2();
        System.out.println("--- NHAP THONG TIN NHAN VIEN ---");
        b2.nhap();
        System.out.println("\n--- THONG TIN NHAN VIEN ---");
        b2.xuat();
    }
}


