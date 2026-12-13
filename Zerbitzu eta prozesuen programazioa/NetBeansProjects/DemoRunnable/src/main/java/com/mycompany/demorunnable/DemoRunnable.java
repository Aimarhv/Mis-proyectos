/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.demorunnable;

/**
 *
 * @author aimar
 */
// Runnable interfazea inplementatzen duen klasea
public class DemoRunnable implements Runnable {

    // Hariaren izena gordetzeko atributu pribatua
    private String nombre;

    // Eraikitzailea: hariaren izena jasotzen du
    public DemoRunnable(String nom) {
        nombre = nom;
    }

    // Hariaren lana: start() deitzean exekutatzen da
    public void run() {
        try {
            // 0 eta 4999 arteko milisegundo kopuru aleatorioa
            int x = (int) (Math.random() * 5000);
            // Haria x milisegundotan lo uzten du
            Thread.sleep(x);
            // Esnatzean, bere izena eta lo egon den denbora inprimatzen ditu
            System.out.println("Ni naiz: " + nombre + " Lo egon naiz " + x + " milisegundo");
        } catch (Exception ex) {
            // Lo dagoen bitartean etenez gero, errorea inprimatzen du
            System.out.println(ex);
        }
    }

    // ---------- A5: aurreko bertsioa (join gabe) ----------
    /*
    public static void main(String[] args) {
        // Hiru hari sortu: Runnable objektua Thread-i pasatuz (Ana, Luis, Jon)
        Thread t1 = new Thread(new DemoRunnable("Ana"));
        Thread t2 = new Thread(new DemoRunnable("Luis"));
        Thread t3 = new Thread(new DemoRunnable("Jon"));

        // Hiru hariak abiarazten ditu, aldi berean exekutatzen dira
        t1.start();
        t2.start();
        t3.start();

        // main-ek ez ditu hariak itxaroten: berehala inprimatzen du, hariak lo dauden bitartean
        System.out.println("main()-aren amaiera eta, beraz, programaren amaiera");
    }
    */

    // ---------- A4: bertsio berria (join erabiliz) ----------
    public static void main(String[] args) {
        // Hiru hari sortu: Runnable objektua Thread-i pasatuz (Ana, Luis, Jon)
        Thread t1 = new Thread(new DemoRunnable("Ana"));
        Thread t2 = new Thread(new DemoRunnable("Luis"));
        Thread t3 = new Thread(new DemoRunnable("Jon"));

        // Hiru hariak abiarazten ditu, aldi berean exekutatzen dira
        t1.start();
        t2.start();
        t3.start();

        try {
            // join(): main hariak itxaroten du hari bakoitza amaitu arte
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException ex) {
            // Itxaroten ari zen bitartean etenez gero, errorea inprimatzen du
            System.out.println(ex);
        }

        // Hiru hariak amaitu ondoren inprimatzen da, exekuzioaren amaieran
        System.out.println("main()-aren amaiera eta, beraz, programaren amaiera");
    }
}