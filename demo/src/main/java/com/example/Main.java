package com.example;

public class Main {
    public Main(){// có tham số
    
        this.hoten="chua co ten";
        this.tuoi=0;
    }
    }

    }
    String hoten;
    int tuoi;
    void hienthi(){
        System.out.println("hoten:" +hoten);
        System.out.println("tuoi:"+tuoi);}
    public static void main(String[] args) {
        Main b1= new Main();
        b1.hoten="Nguyen Anh Tho";
        b1.tuoi=18;
      b1.hienthi();
    }
    

    }
