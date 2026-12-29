/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class bai3chuong2 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
ArrayList<String> a3= new ArrayList<>();  
System.out.println("nhap so luong sinh vien can them");  
int n= sc.nextInt();
sc.nextLine();
for(int i=0;i<n;i++){
    System.out.println("nhap ho ten tung sinh vien tu ban phim");
String hoten=sc.nextLine();
a3.add(hoten);}
   System.out.println("danh sach sinh vien");
 for( int i=0;i<a3.size();i++)  {
    System.out.println("ho ten sinh vien vua nhap la "+a3.get(i));
    
 }
    }
   


}
