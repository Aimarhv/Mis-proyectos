/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sleephariak;

/**
 *
 * @author aimar
 */
// Thread klasea heredatzen duen klasea: haria "lo egingo" du denbora aleatorio batean
public class SleepHariak extends Thread {

    // Hariaren izena gordetzeko atributua
    private String izena;

    // Eraikitzailea: hariaren izena jasotzen du eta Thread klaseari pasatzen dio
    public SleepHariak(String izena) {
        super(izena);
        this.izena = izena;
    }

    // Hariaren lana: start() deitzean exekutatzen da
    public void run() {
        // 0 eta 4999 arteko milisegundo kopuru aleatorioa lortzen du
        int denbora = (int) (Math.random() * 5000);
        try {
            // sleep(): haria denbora horretan geldirik uzten du (lo egiten du)
            Thread.sleep(denbora);
        } catch (InterruptedException e) {
            // Lo egiten ari zen bitartean etenez gero, mezu hau agertuko da
            System.out.println("Haria eten da: " + izena);
        }
        // Esnatzen denean: bere izena eta lo egon den denbora erakusten ditu
        System.out.println(izena + " esnatu da, " + denbora + " ms lo egin ondoren");
    }
}