/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pingpongrunnable;

/**
 *
 * @author aimar
 */

// Thread-etik heredatu beharrean, Runnable interfazea inplementatzen du
public class Pingpongrunnable implements Runnable {

    // Hariak inprimatuko duen hitza (PING edo PONG)
    private String esaldia;

    // Hitza zenbat aldiz inprimatuko den
    private int aldiz;

    // Eraikitzailea: hitza eta errepikapen kopurua jasotzen ditu
    public Pingpongrunnable(String zerEsan, int zenbatAldiz) {
        esaldia = zerEsan;
        aldiz = zenbatAldiz;
    }

    // Hariaren lana: start() deitzean exekutatzen da
    public void run() {
        // Hitza "aldiz" aldiz inprimatzen du, lerro-jauzirik gabe
        for (int i = 1; i <= aldiz; i++)
            System.out.print(esaldia + " ");
        // Runnable-k ez du getName(); Thread.currentThread() unean exekutatzen ari den haria itzultzen du
        System.out.println("Hariaren exekuzioa amaitu da: " + Thread.currentThread().getName());
    }
}