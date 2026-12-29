/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class demo {
    // khai báo thuộc tính // private tính đóng gói
   private  String hoten;
   private double diem;
    // tạo constructer

    public demo(double diem, String hoten) {
        this.diem = diem;
        this.hoten = hoten;
    }
// getter 

    public String getHoten() {
        return hoten;
    }

    public double getDiem() {
        return diem;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public void setDiem(double diem) {
        if(diem<0 || diem>0){
            System.err.println("diem chi hop le khi tu 0 den 10");
        } else{
            this.diem = diem;

        }
       
    }
public static void main(String[] args) {
    demo d1= new demo(8,"an");
    //thiet lap ddiem cho sinh vien
    d1.setDiem(11.5);
    System.err.println(d1.getDiem());

    
}

}
