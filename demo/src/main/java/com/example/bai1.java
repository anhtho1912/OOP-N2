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
}
