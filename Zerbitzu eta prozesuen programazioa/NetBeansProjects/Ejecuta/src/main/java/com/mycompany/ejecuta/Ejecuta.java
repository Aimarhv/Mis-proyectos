/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejecuta;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class Ejecuta {

    public static void main(String[] args) throws IOException, InterruptedException {

        // Komandorik pasatu ez bada, abisua eman eta programa amaitu
        if (args.length <= 0) {
            System.err.println("Need command to run");
            System.exit(-1);
        }

        // ProcessBuilder-ek errore-irteera zuzenean fitxategi batera birbideratzea ahalbidetzen du
        File fichero = new File("errore.txt");
        ProcessBuilder pb = new ProcessBuilder(args);
        pb.redirectError(fichero);   // stderr -> errore.txt

        // Prozesua abiarazi eta amaitu arte itxaron,
        // fitxategia osorik egon dadin irakurri aurretik
        Process process = pb.start();
        process.waitFor();

        // errore.txt fitxategiaren edukia erakutsi
        System.out.println("Error of running " + Arrays.toString(args) + " is:");

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}