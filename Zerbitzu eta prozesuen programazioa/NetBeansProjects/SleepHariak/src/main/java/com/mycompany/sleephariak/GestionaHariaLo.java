/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sleephariak;

/**
 *
 * @author aimar
 */
public class GestionaHariaLo {

    public static void main(String[] args) {
        // Hiru hari sortu, bakoitza bere izenarekin
        SleepHariak h1 = new SleepHariak("Haria1");
        SleepHariak h2 = new SleepHariak("Haria2");
        SleepHariak h3 = new SleepHariak("Haria3");

        // Hiru hariak abiarazten ditu, aldi berean exekutatzen dira
        h1.start();
        h2.start();
        h3.start();
    }
}
