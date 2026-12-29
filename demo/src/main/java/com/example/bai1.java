/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example;


/**
 *
 * @author Admin
 */
public class bai1 {
    int x;
    int y;
    public bai1(){
      this.x=0; 
        this.y=0;
        
    }
    public bai1( int x,int y){
        this.x=x;
        this.y=y;
    }
public void diChuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
     void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + "," + y + ")\n");
    }
    public void khoi_gan(int a, int b) {   

this.x = a;
this.y = b;
}
     public static void main(String[] args) {
        bai1 p1 = new bai1(); // Khai báo đối tượng p1 thuộc lớp Point

        // Thao tác với đối tượng p1
        p1.hien_thi();

        // Khởi gán giá trị cho p1
        p1.khoi_gan(3, 5);
        p1.hien_thi();
           p1.hien_thi();

        // Di chuyển p1
        p1.diChuyen(2, 5);
        p1.hien_thi();

        System.out.print("\n");
    }

}