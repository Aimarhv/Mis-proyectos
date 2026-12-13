/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pingpongthread;

/**
 *
 * @author aimar
 */
// Thread klasea heredatzen du. Orain eraikitzaileak hariaren izena ere jasotzen du (hiloPI, hiloPO).
public class PingPongThread extends Thread {

    // Hariak inprimatuko duen hitza (PING edo PONG)
    private String frase;

    // Hitza zenbat aldiz inprimatuko den
    private int veces;

    // Eraikitzailea: hitza, errepikapen kopurua eta hariaren izena jasotzen ditu
    public PingPongThread(String queDecir, int cuantasVeces, String nombre) {
        // super(nombre): Thread klaseari izena pasatzen dio, getName()-ek izen hori itzul dezan
        super(nombre);
        frase = queDecir;
        veces = cuantasVeces;
    }

    // Hariaren lana: start() deitzean exekutatzen da
    public void run() {
        // Hitza "veces" aldiz inprimatzen du, lerro-jauzirik gabe
        for (int i = 1; i <= veces; i++)
            System.out.print(frase + " ");
        // Amaieran, hariaren izena erakusten du: orain hiloPI edo hiloPO
        System.out.println("Ha finalizado la ejecución del hilo: " + getName());
    }
}