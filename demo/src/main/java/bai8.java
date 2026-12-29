/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class bai8 {
   private String tenSanpham;
   private double donGia;
   private double giamGia;
   public bai8(){
    this.tenSanpham="  ";
    this.donGia=0;
    this.giamGia=0;

   }
    public  bai8(String tenSanpham,double donGia, double giamGia ){
        this.tenSanpham= tenSanpham;
        this.donGia=donGia;
        this.giamGia=giamGia;
    }
    


    public  bai8 (String tenSanpham, double donGia){
        this(tenSanpham,donGia,0);
    }

 public static void main(String[] args) {
bai8 sp1 = new bai8();
System.out.println("SAN PHAM GIAM GIA");
sp1.xuat();
System.out.println("SAN PHAM KHONG GIAM GIA");
sp1.xuat();



     
 }

    public String getTenSanpham() {
        return tenSanpham;
    }

    public void setTenSanpham(String tenSanpham) {
        this.tenSanpham = tenSanpham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    public void xuat(){
    System.out.println("TEN SAN PHAM:"+this.tenSanpham);
    System.out.println(" giam gia :"+this.giamGia);
    System.out.println("don gia:"+this.donGia);

 }
 public void nhap(){
    Scanner scanner= new Scanner(System.in);
    System.out.println("nhap don gia");
    this.donGia=scanner.nextDouble();
    System.out.println("nhap giam gia");
    this.giamGia=scanner.nextDouble();
    System.out.println("nhap ten san pham ");
    this.tenSanpham=scanner.nextLine();

}
}