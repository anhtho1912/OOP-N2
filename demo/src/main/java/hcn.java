/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class hcn {
    private int dai;
    private int rong;
    public hcn(){
        this.dai=0;
        this.rong=0;
    }
    public hcn(int dai, int rong) {
        this.dai = dai;
        this.rong = rong;
    }
    public int dientichcn(){
        return this.dai* this.rong;
    }
    public void nhap(){
        Scanner scanner= new Scanner(System.in);
System.out.println("NHAP CHIEU DAI");
 this.dai= scanner.nextInt();
System.out.println("NHAP CHIEU RONG");
 this.dai=scanner.nextInt();

    }
    public  void isSquare(){
        if(this.rong==this.dai){
            System.out.println("BẠN VỪA NHẬP HÌNH VUÔNG");
        }else{
            System.out.println("BẠN VÙA NHẬP HÌNH CHỮ NHÂTL");

        }

    }

 public static void main(String[] args) {
     hcn hcn1= new hcn();
     hcn1.nhap();
     System.out.println("DIEN TICH HCN"+hcn1.dientichcn());
     hcn1.isSquare();
     
    

 }   

}
