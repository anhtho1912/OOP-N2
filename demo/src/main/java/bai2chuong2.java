/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Admin
 */public class bai2chuong2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> a2= new ArrayList<>();
        System.out.println("nhap phan tu n");
        int n= sc.nextInt();
        for(int i =0; i<n;i++){
            System.out.println("nhap so luong cac phan tu");
            double a =sc.nextDouble();
             a2.add(a);
        }
        System.out.println("so n vua nhap la "+a2);
             double tong=0;
       for(double x:a2){
          tong+=x;
       }
        System.out.println(" tong so luong phan tu "+tong);
       
       
     if(a2.size()>0){
        double trungbinh = tong /a2.size();
        System.out.println("tong trung binh"+trungbinh);

     }else{
        System.out.println("k tính dc");

     }
       
    }
}



