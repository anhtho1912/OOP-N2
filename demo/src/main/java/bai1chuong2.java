/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
/**
 *
 * @author Admin
 */ import java.util.Scanner;
public class bai1chuong2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
    ArrayList <Integer> a1= new ArrayList<>();
    System.out.println(" nhap so n vao ");
    int n= sc.nextInt();
    for(int i=0; i<n;i++){
        System.out.println("nhap so luong phan tu ");
    int so =sc.nextInt();
    a1.add(so);    
    }
 System.out.println("hien thi danh sach vua nhap "+a1);
 System.out.println("so luong vua nhap "+a1.size());
    
}
}

