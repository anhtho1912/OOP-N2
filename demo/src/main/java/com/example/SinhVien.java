/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class SinhVien {
int mssv;
String hoten;
// k có tham số
public SinhVien(){
    this.mssv=0;
    this.hoten="null";


}
public SinhVien(int mssv, String hoten){
    this.mssv=mssv;
    this.hoten=hoten;
}
void hienthi(){
    System.out.println("Ma sinh vien:"+this.mssv+"\n hoten:"+this.hoten);
}
public static void main(String[]args){
    Scanner sc= new Scanner(System.in);
    SinhVien m1= new SinhVien();
    System.out.println("nhap thong tin m1(mac dinh):");
    m1.hienthi();  
    System.out.println("\n nhap so sinh vien m2:");
    System.out.println("nhap mssv:");

    int m2=sc.nextInt();
    sc.nextLine();
    System.out.println("nhap ho ten:");
    String hoten=sc.nextLine();
    SinhVien m3= new SinhVien(m2,hoten);
    m3.hienthi();
    System.out.println("\n nhap thong tin m3:");
sc.close();
   



}
}
