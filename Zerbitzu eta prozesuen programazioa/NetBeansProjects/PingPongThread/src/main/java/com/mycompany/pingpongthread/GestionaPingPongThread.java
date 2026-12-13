/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pingpongthread;

/**
 *
 * @author aimar
 */
public class GestionaPingPongThread {

    public static void main(String[] args) {
        // Hariak sortu: hitza, errepikapenak eta izena (hiloPI, hiloPO) pasatuz
        PingPongThread r1 = new PingPongThread("PING", 33, "hiloPI");
        PingPongThread r2 = new PingPongThread("PONG", 10, "hiloPO");

        // Bi hariak abiarazten ditu, aldi berean exekutatzen dira
        r1.start();
        r2.start();
    }
}