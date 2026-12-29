/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class student {
    private String hoTen;
    private double diemToan;
    private double diemHoa;

    public student(String hoTen, double diemToan, double diemHoa) {
        this.hoTen=hoTen;
        this.diemToan=diemToan;
        this.diemHoa=diemHoa;
    }
    

    
 public double diemtrungbinh(){
    return (diemToan +diemHoa)/2;


}



 public String getHoTen() {
    return hoTen;
 }
 public static void main(String[] args) {
     Scanner scanner= new Scanner(System.in);
     System.out.println("NHAP HO TEN SINH VIEN");
     String hoTen= scanner.nextLine();
     System.out.println("NHAP DIEM TOAN");
     double diemToan= scanner.nextDouble();
     System.out.println("NHAP DIEM HOA");
     double diemHoa= scanner.nextDouble();
     student sv= new student(hoTen,diemToan,diemHoa);
     System.out.println("Sinhvien:"+sv.getHoTen());
     System.out.println("diemtrungbinh:"+sv.diemtrungbinh());

 }}

