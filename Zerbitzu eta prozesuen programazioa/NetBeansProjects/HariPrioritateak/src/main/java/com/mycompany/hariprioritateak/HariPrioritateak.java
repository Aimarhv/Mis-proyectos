/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hariprioritateak;

/**
 * A6: Hariei lehentasunak esleitzea (priorities)
 * Hiru hari sortzen dira: MIN_PRIORITY, NORM_PRIORITY eta MAX_PRIORITY.
 * Hari guztiek lan bera egiten dute eta amaitzean zein postutan amaitu duten erakusten da.
 *
 * @author aimar
 */
public class HariPrioritateak {

    // Amaitzeko ordenaren kontagailua (partekatua, horregatik synchronized)
    private static int posizioa = 0;

    private static synchronized int hurrengoPosizioa() {
        return ++posizioa;
    }

    static class Langilea extends Thread {

        public Langilea(String izena, int lehentasuna) {
            super(izena);
            setPriority(lehentasuna);
        }

        @Override
        public void run() {
            long hasiera = System.currentTimeMillis();
            System.out.println(getName() + " HASTEN DA (lehentasuna " + getPriority() + ")");

            // CPU karga, lehentasunak eragina izan dezan
            double emaitza = 0;
            for (long i = 1; i <= 400_000_000L; i++) {
                emaitza += Math.sqrt(i) % 7;
            }

            long iraupena = System.currentTimeMillis() - hasiera;
            System.out.println(getName() + " AMAITZEN DA " + hurrengoPosizioa()
                    + ". postuan (" + iraupena + " ms) [" + (emaitza > 0) + "]");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Langilea minimoa = new Langilea("Haria-MIN", Thread.MIN_PRIORITY);   // 1
        Langilea normala = new Langilea("Haria-NORM", Thread.NORM_PRIORITY); // 5
        Langilea maximoa = new Langilea("Haria-MAX", Thread.MAX_PRIORITY);   // 10

        // Lehentasun txikienekoa lehenengo abiarazten da: start()-en ordenak ez du emaitza zehazten
        minimoa.start();
        normala.start();
        maximoa.start();

        minimoa.join();
        normala.join();
        maximoa.join();

        System.out.println("Programaren amaiera.");
    }
}