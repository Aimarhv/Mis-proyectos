/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.biharidemo2;

/**
 *
 * @author aimar
 */
public class BiHariDemo2 {

    public static void main(String[] args) {
        // Runnable motako bi objektu sortu, bakoitza bere izenarekin.
        // Oraindik ez dira hariak: hariaren lana besterik ez dira.
        SimpleHiloR hilo1 = new SimpleHiloR("HiloA");
        SimpleHiloR hilo2 = new SimpleHiloR("HiloB");

        // Thread bi objektu sortu, Runnable-ak parametro gisa pasatuz.
        // Thread-ak hari erreala kudeatzen du; Runnable-ak zer egin behar duen esaten dio.
        Thread h1 = new Thread(hilo1);
        Thread h2 = new Thread(hilo2);

        // start(): hari berria sortu eta bere run() metodoa abiarazten du.
        // Bi hariak ia aldi berean hasten dira, eta main hariak ez ditu itxaroten.
        h1.start();
        h2.start();
    }
}
