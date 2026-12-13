/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biharidemo2;

/**
 *
 * @author aimar
 */
public class SimpleHiloR implements Runnable {

    // Hariaren izena gordetzeko atributu pribatua (HiloA, HiloB...)
    private String nombre;

    // Eraikitzailea: hariari izena ematen dio objektua sortzean
    public SimpleHiloR(String nom) {
        nombre = nom;
    }

    // Hariak egin behar duen lana. Haria hasten denean (start) metodo hau exekutatzen da.
    public void run() {
        // 0tik 4ra bitarteko begizta: 5 mezu inprimatzen ditu
        for (int i = 0; i < 5; i++) {
            // Zenbakia eta hariaren izena erakusten ditu (adib.: 0.HiloA)
            System.out.println(i + "." + nombre);
        }
        // Begizta amaitutakoan, hariak amaitu duela jakinarazten du
        System.out.println("El hilo " + nombre + " ha terminado");
    }
}
