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
public class bai5chuong2 {
    Scanner sc= new Scanner(System.in);
        ArrayList<String> ds = new ArrayList<>();
      public void nhap(){   
            System.out.println("nhap danh sach ho ten");
            System.out.println("nhap so luong danh sach");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i =0; i<n;i++){
            System.out.println("ho ten ng thu nhat"+(0+1));
            ds.add(sc.nextLine());

        }}
        public void xuat(){
            System.out.println("...............................");
            System.out.println("xuat ra danh sach");
            System.out.println(ds);
        }
        public void sapxep(){
            System.out.println(".............");
            System.out.println("săp xep danh sach");
       Collections.shuffle(ds);
       System.out.println(ds);
        }
        public void ngaunhien(){
             Collections.shuffle(ds);
             System.out.println("DANH SACH NGAU NHIEN");
             xuat();


        }
        public void xoa(){
            System.out.println("...............");
            System.out.println("nhap ten can xoa");
            String ten=sc.nextLine();
            boolean timThay=false;
            for(int i=0;i<ds.size();i++){
                if(ds.get(i).equalsIgnoreCase(ten)){
                    ds.remove(i);
                    timThay=true;

                }
                if(timThay){
                    System.out.println("K CO TRONG DANH SACH");
                    System.out.println("DA TIM THAY");
                    System.out.println(ds);
                }
            }
           
        }
         public void menu(){
             int chon;
             do{
               System.out.println("meunu");
               System.out.println("1.nhap ho ten");
            System.out.println("2.xuat");
            System.out.println("3.sapxep va xuat");
            System.out.println("4.xuat ngau nhien");
            System.out.println("5.tim va xoa");
            System.out.println("0.thoat chuong trinh");
            System.out.print("moi ban chon tu (0-5)");
                chon=sc.nextInt();
                sc.nextLine();
                switch (chon) {
                    case 1:
                        nhap();
                        break;
                          case 2:
                        xuat();
                        break;
                          case 3:
                        sapxep();
                    
                        break;
                          case 4:
                        ngaunhien();
                        break;
                          case 5:
                        xoa();
                        break;
                        case 0:
                            System.out.println("thoat khoi chuong trinh");
                            break;

                         
                    default:
                          System.out.println("chon sai vui long tu 0-5");}}
                          while(chon!=0);}
            
                
               

                 public static void main(String[]args){
                    bai5chuong2 b5= new bai5chuong2();
                    b5.menu();
                    
                }
                }
                
            

             
            
        
            
                          
                
             
        
    


