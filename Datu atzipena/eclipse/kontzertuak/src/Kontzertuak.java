import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Kontzertuak {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Datuak arrayetan (posizio berdina = erregistro berdina)
        int[] id = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

        String[] taldea = {
                "DONNY BENET (post-disco, Sydney)",
                "DAVID PALOMAR + RAFAEL RODRIGUEZ",
                "FERNANDO ALFARO (pop, indie, rock, Albacete)",
                "YUNG BEEF DJ SET (trap, reggaeton, dancehall)",
                "15 YEARS OF PHONICA: ROMAN FLUGEL + SIMONE",
                "LOS HERMANOS CUBERO (folk, americana, acordeon)",
                "WREKMEISTER HARMONIES (post-rock, metal)",
                "IZAR & STAR: JUANJO NAVAS (flamenco) + SON",
                "LOS TIKI PHANTOMS (surf, r'n'r, BCN) + MONTE",
                "GUS DAPPERTON (new wave, synth, dream-pop)",
                "ID: GIULIANO LOMONTE (deep, tech, hypnotic)",
                "ROBBY PEOPLES & THE CONGRESS (rock&roll)",
                "KAMCHATKA (hard rock, stoner, blues, SWE)"
        };

        LocalDate[] data = {
                LocalDate.of(2019, 2, 5),
                LocalDate.of(2019, 2, 7),
                LocalDate.of(2019, 2, 8),
                LocalDate.of(2019, 2, 8),
                LocalDate.of(2019, 2, 9),
                LocalDate.of(2019, 2, 9),
                LocalDate.of(2019, 2, 11),
                LocalDate.of(2019, 2, 14),
                LocalDate.of(2019, 2, 15),
                LocalDate.of(2019, 2, 16),
                LocalDate.of(2019, 2, 16),
                LocalDate.of(2019, 2, 17),
                LocalDate.of(2019, 2, 19)
        };

        LocalTime[] ordua = {
                LocalTime.of(21, 0),
                LocalTime.of(20, 0),
                LocalTime.of(21, 0),
                LocalTime.of(23, 59),
                LocalTime.of(23, 59),
                LocalTime.of(22, 0),
                LocalTime.of(20, 0),
                LocalTime.of(20, 0),
                LocalTime.of(21, 0),
                LocalTime.of(21, 0),
                LocalTime.of(23, 59),
                LocalTime.of(20, 30),
                LocalTime.of(20, 30)
        };

        double[] taquilla = {7.00, 15.00, 10.00, 11.00, 11.00, 8.00, 10.00, 8.00, 10.00, 10.00, 11.00, 10.00, 10.00};
        double[] precio = {10.00, 18.00, 13.00, 15.00, 15.00, 11.00, 13.00, 10.00, 13.00, 15.00, 15.00, 13.00, 13.00};

        menuaExekutatu(sc, id, taldea, data, ordua, taquilla, precio);

        sc.close();
    }

    // ================= MENUA =================

    public static void menuaExekutatu(Scanner sc, int[] id, String[] taldea, LocalDate[] data,
                                      LocalTime[] ordua, double[] taquilla, double[] precio) {
        int aukera;
        do {
            menuaInprimitu();
            aukera = zenbakiaIrakurri(sc, "Aukeratu bat: ");

            switch (aukera) {
                case 1:
                    erregistroGuztiakZerrendatu(id, taldea, data, ordua, taquilla, precio);
                    break;
                case 2:
                    kodeaBidezKontsultatu(sc, id, taldea, data, ordua, taquilla, precio);
                    break;
                case 3:
                    batezbestekoaErakutsi(sc, taquilla, precio);
                    break;
                case 4:
                    balioHandienaErakutsi(sc, id, taldea, data, ordua, taquilla, precio);
                    break;
                case 5:
                    dataZaharrenaErakutsi(id, taldea, data, ordua, taquilla, precio);
                    break;
                case 6:
                    kateLuzeenaErakutsi(id, taldea, data, ordua, taquilla, precio);
                    break;
                case 0:
                    System.out.println("Programa itxi da. Agur!");
                    break;
                default:
                    System.out.println("Aukera ez da baliozkoa. Saiatu berriro.");
            }
            System.out.println();
        } while (aukera != 0);
    }

    public static void menuaInprimitu() {
        System.out.println("===== KONTZERTUEN MENUA =====");
        System.out.println("1. Erregistro guztiak zerrendatu");
        System.out.println("2. Kodearen bidez erregistro bat kontsultatu");
        System.out.println("3. Eremu zenbakizko baten batez-bestekoa");
        System.out.println("4. Eremu baten baliorik handiena duen erregistroa");
        System.out.println("5. Datarik zaharrena duen erregistroa");
        System.out.println("6. Kate luzeena duen erregistroa (Taldea)");
        System.out.println("0. Irten");
    }

    // ================= 1. ERREGISTRO GUZTIAK =================

    public static void erregistroGuztiakZerrendatu(int[] id, String[] taldea, LocalDate[] data,
                                                   LocalTime[] ordua, double[] taquilla, double[] precio) {
        System.out.println("--- ERREGISTRO GUZTIAK ---");
        goiburuaInprimitu();
        for (int i = 0; i < id.length; i++) {
            erregistroaInprimitu(i, id, taldea, data, ordua, taquilla, precio);
        }
        System.out.println(id.length + " erregistro guztira");
    }

    public static void goiburuaInprimitu() {
        System.out.printf("%-3s %-50s %-10s %-5s %9s %9s%n", "Id", "Taldea", "Data", "Ordua", "Taquilla", "Precio");
    }

    // i posizioko erregistroa inprimatzen du
    public static void erregistroaInprimitu(int i, int[] id, String[] taldea, LocalDate[] data,
                                            LocalTime[] ordua, double[] taquilla, double[] precio) {
        DateTimeFormatter formatua = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.printf("%-3d %-50s %-10s %-5s %8.2f€ %8.2f€%n",
                id[i], taldea[i], data[i].format(formatua), ordua[i], taquilla[i], precio[i]);
    }

    // ================= 2. KODEAREN BIDEZ KONTSULTATU =================

    public static void kodeaBidezKontsultatu(Scanner sc, int[] id, String[] taldea, LocalDate[] data,
                                             LocalTime[] ordua, double[] taquilla, double[] precio) {
        int kodea = zenbakiaIrakurri(sc, "Bilatu nahi duzun kodea: ");
        int pos = kodeaBilatu(id, kodea);

        if (pos == -1) {
            System.out.println("Ez dago " + kodea + " kodea duen erregistrorik.");
        } else {
            goiburuaInprimitu();
            erregistroaInprimitu(pos, id, taldea, data, ordua, taquilla, precio);
        }
    }

    // Kodea duen posizioa itzultzen du, edo -1 ez badago
    public static int kodeaBilatu(int[] id, int kodea) {
        for (int i = 0; i < id.length; i++) {
            if (id[i] == kodea) {
                return i;
            }
        }
        return -1;
    }

    // ================= 3. BATEZ-BESTEKOA =================

    public static void batezbestekoaErakutsi(Scanner sc, double[] taquilla, double[] precio) {
        int aukera = eremuaAukeratu(sc);

        if (aukera == 1) {
            System.out.printf("Taquilla eremuaren batez-bestekoa: %.2f€%n", batezbestekoaKalkulatu(taquilla));
        } else {
            System.out.printf("Precio eremuaren batez-bestekoa: %.2f€%n", batezbestekoaKalkulatu(precio));
        }
    }

    public static double batezbestekoaKalkulatu(double[] balioak) {
        double batura = 0;
        for (int i = 0; i < balioak.length; i++) {
            batura = batura + balioak[i];
        }
        return batura / balioak.length;
    }

    // 1 (Taquilla) edo 2 (Precio) itzultzen du
    public static int eremuaAukeratu(Scanner sc) {
        int aukera;
        System.out.println("Zein eremu nahi duzu?");
        System.out.println("1. Taquilla");
        System.out.println("2. Precio");
        do {
            aukera = zenbakiaIrakurri(sc, "Aukeratu (1-2): ");
        } while (aukera != 1 && aukera != 2);
        return aukera;
    }

    // ================= 4. BALIORIK HANDIENA =================

    public static void balioHandienaErakutsi(Scanner sc, int[] id, String[] taldea, LocalDate[] data,
                                             LocalTime[] ordua, double[] taquilla, double[] precio) {
        int aukera = eremuaAukeratu(sc);

        double[] eremua;
        if (aukera == 1) {
            eremua = taquilla;
        } else {
            eremua = precio;
        }

        double max = balioHandiena(eremua);

        System.out.println("Balio handiena (" + max + "€) duten erregistroak:");
        goiburuaInprimitu();
        // Balio handiena duten guztiak inprimatzen dira (berdinketak badaude)
        for (int i = 0; i < eremua.length; i++) {
            if (eremua[i] == max) {
                erregistroaInprimitu(i, id, taldea, data, ordua, taquilla, precio);
            }
        }
    }

    public static double balioHandiena(double[] balioak) {
        double max = balioak[0];
        for (int i = 1; i < balioak.length; i++) {
            if (balioak[i] > max) {
                max = balioak[i];
            }
        }
        return max;
    }

    // ================= 5. DATARIK ZAHARRENA =================

    public static void dataZaharrenaErakutsi(int[] id, String[] taldea, LocalDate[] data,
                                             LocalTime[] ordua, double[] taquilla, double[] precio) {
        LocalDate zaharrena = dataZaharrena(data);

        System.out.println("Datarik zaharrena duten erregistroak:");
        goiburuaInprimitu();
        // Data hori duten guztiak inprimatzen dira
        for (int i = 0; i < data.length; i++) {
            if (data[i].isEqual(zaharrena)) {
                erregistroaInprimitu(i, id, taldea, data, ordua, taquilla, precio);
            }
        }
    }

    public static LocalDate dataZaharrena(LocalDate[] datak) {
        LocalDate zaharrena = datak[0];
        for (int i = 1; i < datak.length; i++) {
            if (datak[i].isBefore(zaharrena)) {
                zaharrena = datak[i];
            }
        }
        return zaharrena;
    }

    // ================= 6. KATE LUZEENA =================

    public static void kateLuzeenaErakutsi(int[] id, String[] taldea, LocalDate[] data,
                                           LocalTime[] ordua, double[] taquilla, double[] precio) {
        int luzeera = kateLuzeenarenLuzeera(taldea);

        System.out.println("'Taldea' eremuan kate luzeena (" + luzeera + " karaktere) duten erregistroak:");
        goiburuaInprimitu();
        // Luzera hori duten guztiak inprimatzen dira (berdinketak badaude)
        for (int i = 0; i < taldea.length; i++) {
            if (taldea[i].length() == luzeera) {
                erregistroaInprimitu(i, id, taldea, data, ordua, taquilla, precio);
            }
        }
    }

    public static int kateLuzeenarenLuzeera(String[] testuak) {
        int max = testuak[0].length();
        for (int i = 1; i < testuak.length; i++) {
            if (testuak[i].length() > max) {
                max = testuak[i].length();
            }
        }
        return max;
    }

    // ================= ERROREEN KONTROLA =================

    // Zenbaki oso bat eskatzen du, baliozkoa sartu arte
    public static int zenbakiaIrakurri(Scanner sc, String mezua) {
        System.out.print(mezua);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.println("Zenbaki oso bat sartu behar duzu.");
            System.out.print(mezua);
        }
        int zenbakia = sc.nextInt();
        sc.nextLine();
        return zenbakia;
    }
}
