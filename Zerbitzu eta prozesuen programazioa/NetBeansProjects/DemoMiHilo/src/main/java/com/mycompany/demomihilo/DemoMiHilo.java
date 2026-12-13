/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.demomihilo;

/**
 *
 * @author aimar
 */
public class DemoMiHilo extends Thread{
    private String nombre;
   
    public DemoMiHilo(String nom){
        nombre=nom;
    }
   
    public void run(){
      for (int i=0; i<5;i++)
      {
          System.out.println(nombre + " - "+i);
          //Thread.yield(); // PUZaren erabilera beste hariari utzi
      }
       
    }
   
    public static void main(String[] args) {
        DemoMiHilo t1= new DemoMiHilo("Ana");
        DemoMiHilo t2= new DemoMiHilo("Luis");
     
        t1.start();
        t2.start();
       
    }
}

