/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class bai9 {
    private String tenSanpham;
    private double donGia;
    private double giamGia;
public bai9(){
    this.giamGia=0;
    this.donGia=0;
    this.tenSanpham="";
}
public bai9(String tenSanpham, double donGia, double giamGia){
    this.giamGia=giamGia;
    this.donGia=donGia;
    this.tenSanpham=tenSanpham; 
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
    
   public void xuat() {
        System.out.println("Ten san pham: " + getTenSanpham());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
    }
     public static void main(String[] args) {
        bai9 sp = new bai9();

        sp.setTenSanpham("Laptop");
        sp.setDonGia(15000000);
        sp.setGiamGia(1000000);

        System.out.println("THONG TIN SAN PHAM");
        sp.xuat();
}}
