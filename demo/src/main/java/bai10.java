/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class bai10 {
    private String mssv;
    private String hoten;
    private int tuoi;
    private float diemtrungbinh;
   
    public bai10(){
        this.hoten="";
        this.diemtrungbinh=0;
        this.mssv="";
        this.tuoi=0;

    }
    public bai10(String mssv,String hoten,int tuoi, float diemtrungbinh){
        this.diemtrungbinh=diemtrungbinh;
        this.hoten=hoten;
        this.tuoi=tuoi;
        this.mssv=mssv;



    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public int getTuoi() {
     return tuoi;
       
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
         if(tuoi>=18 && tuoi <=100){
            System.out.println("ĐỦ 18 -100 TUOI");

        }
        else{
            System.out.println("CHUA ĐỦ 18 -100 TUOI");
        
        }
    }

    public float getDiemtrungbinh() {
        return diemtrungbinh;
    }

    public void setDiemtrungbinh(float diemtrungbinh) {
      
        if(diemtrungbinh <=0 && diemtrungbinh<=10 ){
  this.diemtrungbinh = diemtrungbinh;
        }
        else{
            System.out.println("điểm k hợp lệ");
        }
    }
public String xeploaihocluc(){
    if(diemtrungbinh>=8){
        return "gioi";
    }else if(diemtrungbinh>=6.5){
        return "kha";
    }else if(diemtrungbinh>=5){
        return "trung binh";
    }else {
        return "yếu";
    }

}
public void hienthithongtin(){
    System.out.println("ma so sinh vien"+this.mssv);
    System.out.println("ho ten"+this.hoten);
    System.out.println("tuoi"+this.tuoi);
    System.out.println("diem trung binh"+this.diemtrungbinh);
    System.out.println("xep loai hoc luc"+this.xeploaihocluc());
}
public static void main(String[] args) {
    bai10 sv = new bai10("501260098", "Nguyen Van A", 20, 6.0f);
    sv.hienthithongtin();
}
}
