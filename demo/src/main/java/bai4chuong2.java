/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class bai4chuong2 {
    public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
        ArrayList<Integer> a4= new ArrayList<>();
        System.out.println("nhap n  ");
        int n= sc.nextInt();
        for( int i =0; i<n;i++){
            System.out.println(" nhap so nguyen vao giup toi nhé ");
            a4.add(sc.nextInt());
        }
    Collections.sort(a4);
    System.out.println("tang dan"+a4);
    Collections.reverse(a4);
    System.out.println("giam dan"+a4);
    }
}
