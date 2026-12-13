/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pingpongrunnable;

/**
 *
 * @author aimar
 */
public class GestionaPingPongRunnable {

    public static void main(String[] args) {
        // Runnable motako bi objektu sortu
        Pingpongrunnable e1 = new Pingpongrunnable("PING", 33);
        Pingpongrunnable e2 = new Pingpongrunnable("PONG", 10);

        // Thread objektuak sortu: Runnable-a eta hariaren izena (hiloPI, hiloPO) pasatzen zaie
        Thread h1 = new Thread(e1, "hiloPI");
        Thread h2 = new Thread(e2, "hiloPO");

        // Bi hariak abiarazten ditu
        h1.start();
        h2.start();
    }
}
