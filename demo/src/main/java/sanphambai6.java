/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class sanphambai6 {
  private  String tenSanpham;
  private  double donGia;
 private double giamGia;

public void sanPhambai6(String tenSanpham, double donGia, double giamGia){
    this.donGia=donGia;
    this.giamGia=giamGia;
    this.tenSanpham=tenSanpham;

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
 public void xuat(){
    System.out.println("TEN SAN PHAM:"+this.tenSanpham);
    System.out.println(" giam gia :"+this.giamGia);
    System.out.println("don gia:"+this.donGia);

 }
 public double getthuenhapkhau(){
   return  this.donGia*0.1;

 }

    public String getTenSanpham() {
        return tenSanpham;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

public static void main(String[] args) {
    sanphambai6 bt6= new sanphambai6();
    System.out.println("NHAP TEN SAN PHAM");
    bt6.nhap();
    bt6.xuat();




    
}
}
