import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/**
 * Programa nagusia: fitxategia aukeratu eta menua kudeatzen du.
 * Eragiketa guztiak AusazkoFitxategia klasean daude; teklatuko sarrera Sarrera klasean.
 */
public class Main {

    // ===================== DATUAK =====================
    // Hasierako taula: 1. aukerak fitxategia hauekin betetzeko baino ez da erabiltzen
    static final Kontzertua[] TAULA = {
            new Kontzertua(1, "DONNY BENET (post-disco, Sydney)", LocalDate.of(2019, 2, 5), LocalTime.of(21, 0), 7.00, 10.00, false),
            new Kontzertua(2, "DAVID PALOMAR + RAFAEL RODRIGUEZ", LocalDate.of(2019, 2, 7), LocalTime.of(20, 0), 15.00, 18.00, true),
            new Kontzertua(3, "FERNANDO ALFARO (pop, indie, rock, Albacete)", LocalDate.of(2019, 2, 8), LocalTime.of(21, 0), 10.00, 13.00, false),
            new Kontzertua(4, "YUNG BEEF DJ SET (trap, reggaeton, dancehall)", LocalDate.of(2019, 2, 8), LocalTime.of(23, 59), 11.00, 15.00, false),
            new Kontzertua(5, "15 YEARS OF PHONICA: ROMAN FLUGEL + SIMONE", LocalDate.of(2019, 2, 9), LocalTime.of(23, 59), 11.00, 15.00, true),
            new Kontzertua(6, "LOS HERMANOS CUBERO (folk, americana, acordeon)", LocalDate.of(2019, 2, 9), LocalTime.of(22, 0), 8.00, 11.00, false),
            new Kontzertua(7, "WREKMEISTER HARMONIES (post-rock, metal)", LocalDate.of(2019, 2, 11), LocalTime.of(20, 0), 10.00, 13.00, false),
            new Kontzertua(8, "IZAR & STAR: JUANJO NAVAS (flamenco) + SON", LocalDate.of(2019, 2, 14), LocalTime.of(20, 0), 8.00, 10.00, true),
            new Kontzertua(9, "LOS TIKI PHANTOMS (surf, r'n'r, BCN) + MONTE", LocalDate.of(2019, 2, 15), LocalTime.of(21, 0), 10.00, 13.00, false),
            new Kontzertua(10, "GUS DAPPERTON (new wave, synth, dream-pop)", LocalDate.of(2019, 2, 16), LocalTime.of(21, 0), 10.00, 15.00, false),
            new Kontzertua(11, "ID: GIULIANO LOMONTE (deep, tech, hypnotic)", LocalDate.of(2019, 2, 16), LocalTime.of(23, 59), 11.00, 15.00, false),
            new Kontzertua(12, "ROBBY PEOPLES & THE CONGRESS (rock&roll)", LocalDate.of(2019, 2, 17), LocalTime.of(20, 30), 10.00, 13.00, false),
            new Kontzertua(13, "KAMCHATKA (hard rock, stoner, blues, SWE)", LocalDate.of(2019, 2, 19), LocalTime.of(20, 30), 10.00, 13.00, true)
    };

    // ===================== MAIN =====================
    public static void main(String[] args) {
        try {
            // Lehenengo fitxategia aukeratzen dugu; null bada erabiltzaileak irten nahi du
            File fitxategia = aukeratuFitxategia();
            if (fitxategia == null) {
                System.out.println("\nPrograma itxi da. Agur");
            } else {
                ejecutarMenu(fitxategia);
            }
        } catch (NoSuchElementException e) {
            // Teklatuko sarrera amaitu da (adib. Ctrl+D)
            System.out.println("\nSarrera amaitu da. Programa itxi da.");
        } finally {
            // finally-ean, errorea gertatu arren Scanner-a itxi dadin
            Sarrera.itxi();
        }
    }

    // ===================== FITXATEGIA AUKERATU =====================

    /**
     * Fitxategiaren ibilbidea eta izena eskatzen ditu.
     * - Badago: goiburua (mota eta bertsioa) eta tamaina zuzenak direla egiaztatzen da.
     * - Ez badago: erabiltzaileak baieztatzen badu, goiburuarekin sortzen da.
     * @return erabiliko den fitxategia, edo null erabiltzaileak irten nahi badu
     */
    static File aukeratuFitxategia() {
        // Begizta amaigabea: fitxategi on bat aukeratu arte edo irten nahi duen arte
        while (true) {
            System.out.println("--- FITXATEGIA AUKERATU ---");
            String ibilbidea = Sarrera.irakurriLerroa(" Direktorioaren Ibilbidea: ");
            // Ibilbidea hutsik badago, programa dagoen direktorioa erabiltzen da
            File dir = ibilbidea.isEmpty() ? new File(System.getProperty("user.dir")) : new File(ibilbidea);

            if (!direktorioaPrestatu(dir)) {
                System.out.println();
                continue; // berriro hasieratik
            }
            String izena = Sarrera.irakurriFitxategiIzena("Fitxategiaren izena: ");
            File f = new File(dir, izena).getAbsoluteFile();

            try {
                if (f.isDirectory()) {
                    System.out.println("Errorea: hori direktorio bat da, ez fitxategi bat.");
                } else if (f.exists()) {
                    // Existitzen bada, goiburua eta tamaina zuzenak diren begiratzen da
                    if (!AusazkoFitxategia.goiburuaZuzenaDa(f)) {
                        System.out.println("Errorea: fitxategiaren goiburua ez da \""
                                + AusazkoFitxategia.GOIBURUA + "\".");
                    } else if (!AusazkoFitxategia.tamainaZuzenaDa(f)) {
                        System.out.println("Errorea: fitxategiaren tamaina ez da koherentea (hondatuta egon daiteke).");
                    } else {
                        System.out.println("Fitxategia ondo dago: " + f.getAbsolutePath() + "\n");
                        return f;
                    }
                } else {
                    // Ez badago, sortu nahi duen galdetzen da
                    System.out.println("Fitxategia ez dago.");
                    if (Sarrera.baieztatu("Sortu nahi duzu?")) {
                        AusazkoFitxategia.sortuHutsik(f);
                        System.out.println("Fitxategia sortu da: " + f.getAbsolutePath() + "\n");
                        return f;
                    }
                }
            } catch (IOException e) {
                System.out.println("Errorea fitxategia irakurtzean/sortzean: " + e.getMessage());
            }

            // Hona iristen bada, fitxategiak ez du balio: beste bat saiatu nahi duen galdetzen da
            if (!Sarrera.baieztatu("Beste fitxategi bat aukeratu nahi duzu?")) {
                return null;
            }
            System.out.println();
        }
    }

    /**
     * Direktorioa prest dagoen egiaztatzen du. Ez badago, sortu nahi duen galdetzen dio
     * erabiltzaileari eta mkdirs()-rekin sortzen du (tarteko karpetak ere sortzen ditu).
     * @return true direktorioa existitzen bada (edo sortu bada)
     */
    static boolean direktorioaPrestatu(File dir) {
        if (dir.isDirectory()) {
            return true;
        }
        if (dir.exists()) {
            // existitzen da baina ez da direktorio bat (fitxategi bat da)
            System.out.println("Errorea: " + dir.getAbsolutePath() + " fitxategi bat da, ez direktorio bat.");
            return false;
        }
        System.out.println("Direktorioa ez dago: " + dir.getAbsolutePath());
        if (!Sarrera.baieztatu("Sortu nahi duzu?")) {
            return false;
        }
        if (dir.mkdirs()) {
            System.out.println("Direktorioa sortu da.");
            return true;
        }
        System.out.println("Errorea: ezin izan da direktorioa sortu (baimenik ez?).");
        return false;
    }

    // ===================== MENUA =====================

    // Menua errepikatzen du 0 aukeratu arte
    static void ejecutarMenu(File f) {
        int opzioa;
        do {
            imprimirMenu(f);
            opzioa = Sarrera.irakurriEnteroa("Aukeratu bat: ", 0);
            try {
                // Aukera bakoitzak bere metodoa du, horrela main-a argiagoa da
                switch (opzioa) {
                    case 1 -> betetzeko(f);
                    case 2 -> hustu(f);
                    case 3 -> bilatuKodea(f);
                    case 4 -> bilatuHitza(f);
                    case 5 -> ezabatu(f);
                    case 6 -> zerrendatuEzabatuak(f);
                    case 7 -> gehitu(f);
                    case 8 -> aldatu(f);
                    case 9 -> zerrendatuGuztiak(f);
                    case 0 -> System.out.println("\nPrograma itxi da. Agur!");
                    default -> System.out.println("Aukera ez da baliozkoa. Berriro saiatu.");
                }
            // AusazkoFitxategia-ko metodoek IOException jaurtitzen dute, hemen harrapatzen dugu
            } catch (FileNotFoundException e) {
                System.out.println("Errorea: ezin da fitxategia aurkitu (" + e.getMessage() + ").");
            } catch (IOException e) {
                System.out.println("Errorea sarrera/irteeran: " + e.getMessage());
            }
            System.out.println();
        } while (opzioa != 0);
    }

    // Menuaren marko-a marrazten du karaktere bereziekin
    static void imprimirMenu(File f) {
        int ancho = 46;
        System.out.println("Fitxategia: " + f.getAbsolutePath());
        System.out.println("╔" + "═".repeat(ancho) + "╗");
        System.out.println("║" + centrar(" KONTZERTUEN MENUA ", ancho) + "║");
        System.out.println("╠" + "═".repeat(ancho) + "╣");
        imprimirOpcion("1", "Fitxategia taulako datuekin bete", ancho);
        imprimirOpcion("2", "Fitxategia hustu", ancho);
        imprimirOpcion("3", "Erregistro bat bilatu (kodea)", ancho);
        imprimirOpcion("4", "Taldean hitz bat duten erregistroak", ancho);
        imprimirOpcion("5", "Erregistro bat ezabatu (logikoa)", ancho);
        imprimirOpcion("6", "Ezabatutako erregistroak zerrendatu", ancho);
        imprimirOpcion("7", "Erregistro bat gehitu", ancho);
        imprimirOpcion("8", "Erregistro baten eremuak aldatu", ancho);
        imprimirOpcion("9", "Erregistro guztiak zerrendatu", ancho);
        System.out.println("╟" + "─".repeat(ancho) + "╢");
        imprimirOpcion("0", "Irten", ancho);
        System.out.println("╚" + "═".repeat(ancho) + "╝");
    }

    static void imprimirOpcion(String num, String texto, int ancho) {
        String linea = " " + num + ". " + texto;
        System.out.println("║" + rellenar(linea, ancho) + "║");
    }

    // Testua zabalera zehatzera iristeko zuriuneak gehitzen ditu (luzeegia bada, mozten du)
    static String rellenar(String s, int ancho) {
        if (s.length() >= ancho) return s.substring(0, ancho);
        return s + " ".repeat(ancho - s.length());
    }

    // Testua erdian jartzen du, ezkerrean eta eskuinean zuriuneak banatuz
    static String centrar(String s, int ancho) {
        int espacios = ancho - s.length();
        int izq = Math.max(espacios / 2, 0), der = Math.max(espacios - izq, 0);
        return " ".repeat(izq) + s + " ".repeat(der);
    }

    // ===================== MENUKO AUKERAK =====================

    /** 1. Fitxategia taulako datuekin betetzen du (aurreko datuak galdu egiten dira). */
    static void betetzeko(File f) throws IOException {
        System.out.println("\n--- FITXATEGIA BETE ---");
        // Datuak galtzen direnez, lehenago baieztapena eskatzen da
        if (!Sarrera.baieztatu("Fitxategiko datu guztiak galduko dira. Jarraitu?")) {
            System.out.println("Eragiketa bertan behera utzi da.");
            return;
        }
        AusazkoFitxategia.bete(f, TAULA);
        System.out.println(TAULA.length + " erregistro idatzi dira.");
    }

    /** Fitxategia hutsik uzten du (goiburua mantentzen da, bestela fitxategia ez litzateke baliozkoa izango). */
    static void hustu(File f) throws IOException {
        System.out.println("\n--- FITXATEGIA HUSTU ---");
        if (!Sarrera.baieztatu("Erregistro guztiak ezabatuko dira. Ziur zaude?")) {
            System.out.println("Eragiketa bertan behera utzi da.");
            return;
        }
        AusazkoFitxategia.sortuHutsik(f); // goiburua bakarrik idazten du
        System.out.println("Fitxategia hutsik dago.");
    }

    /**  Kodea emanda erregistro bat zuzenean bilatzen eta erakusten du. */
    static void bilatuKodea(File f) throws IOException {
        System.out.println("\n--- ERREGISTRO BAT BILATU ---");
        int kodea = Sarrera.irakurriEnteroa("Kodea: ", 1);
        Kontzertua k = AusazkoFitxategia.bilatu(f, kodea);
        // bilatu() null itzultzen du ez badago; id negatiboa badu, ezabatuta dago
        if (k == null) {
            System.out.println("Ez dago " + kodea + " kodea duen erregistrorik.");
        } else if (k.getId() < 0) {
            System.out.println(kodea + " kodeko erregistroa ezabatuta dago.");
        } else {
            System.out.println(Kontzertua.goiburua());
            System.out.println(k);
        }
    }

    /**  Taldean (testu-eremua) hitz bat duten erregistroak zerrendatzen ditu. */
    static void bilatuHitza(File f) throws IOException {
        System.out.println("\n--- HITZA DUTEN ERREGISTROAK ---");
        String hitza = Sarrera.irakurriTestua("Taldean bilatu nahi duzun hitza: ", AusazkoFitxategia.TALDEA_KARAKTEREAK)
                .toLowerCase();
        // Ezabatu gabekoak (id > 0) eta hitza dutenak; toLowerCase(): maiuskulak/minuskulak berdin tratatzeko
        zerrendaInprimatu(f, k -> k.getId() > 0 && k.getTaldea().toLowerCase().contains(hitza),
                "Ez dago \"" + hitza + "\" duen erregistrorik.", "erregistro aurkitu dira.");
    }

    /**  Ezabatze logikoa: id-a -N bihurtzen da (baieztapenarekin). */
    static void ezabatu(File f) throws IOException {
        System.out.println("\n--- ERREGISTROA EZABATU ---");
        int kodea = Sarrera.irakurriEnteroa("Ezabatu nahi duzun erregistroaren kodea: ", 1);
        Kontzertua k = AusazkoFitxategia.bilatu(f, kodea);
        if (k == null) {
            System.out.println("Ez dago " + kodea + " kodea duen erregistrorik.");
            return;
        }
        if (k.getId() < 0) {
            System.out.println("Erregistro hori ezabatuta dago.");
            return;
        }
        // Erregistroa erakusten da (goiburuarekin), erabiltzaileak ziur dagoen ikus dezan
        System.out.println(Kontzertua.goiburua());
        System.out.println(k);
        if (!Sarrera.baieztatu("Erregistro hau ezabatu nahi duzu?")) {
            System.out.println("Eragiketa bertan behera utzi da.");
            return;
        }
        if (AusazkoFitxategia.ezabatu(f, kodea)) {
            System.out.println("Erregistroa ezabatu da (ezabatze logikoa).");
        } else {
            System.out.println("Errorea: ezin izan da ezabatu.");
        }
    }

    /**  Ezabatutako erregistroak (id < 0) zerrendatzen ditu. */
    static void zerrendatuEzabatuak(File f) throws IOException {
        System.out.println("\n--- EZABATUTAKO ERREGISTROAK ---");
        zerrendaInprimatu(f, k -> k.getId() < 0, "Ez dago ezabatutako erregistrorik.", "erregistro ezabatu daude.");
    }

    /** Erregistro berri bat gehitzen du. Kodea automatikoki lortzen da (ahalik eta txikiena). */
    static void gehitu(File f) throws IOException {
        System.out.println("\n--- ERREGISTROA GEHITU ---");
        // Kodea 0 jartzen da; AusazkoFitxategia.gehitu()-k egiazko kodea esleitzen du.
        // Eremuak irakurriDatuak metodoarekin (null = ez dago balio lehenetsirik)
        Kontzertua berria = irakurriDatuak(0, null);
        int kodea = AusazkoFitxategia.gehitu(f, berria);
        System.out.println("Erregistroa gehitu da. Esleitutako kodea: " + kodea);
    }

    /**  Kodearen bidez aukeratutako erregistroaren eremuak aldatzen ditu (ENTER = mantendu). */
    static void aldatu(File f) throws IOException {
        System.out.println("\n--- ERREGISTROA ALDATU ---");
        int kodea = Sarrera.irakurriEnteroa("Aldatu nahi duzun erregistroaren kodea: ", 1);
        Kontzertua k = AusazkoFitxategia.bilatu(f, kodea);
        if (k == null) {
            System.out.println("Ez dago " + kodea + " kodea duen erregistrorik.");
            return;
        }
        if (k.getId() < 0) {
            System.out.println("Erregistro hori ezabatuta dago, ezin da aldatu.");
            return;
        }
        System.out.println("Oraingo datuak:");
        System.out.println(Kontzertua.goiburua());
        System.out.println(k);
        System.out.println("(ENTER sakatu eremu bat aldatu gabe uzteko; kodea ezin da aldatu)");

        // Eremu bakoitzean oraingo balioa ematen da lehenetsi gisa (eremu logikoa barne).
        // Kodea bera mantentzen da, posizioa kodearen araberakoa delako
        Kontzertua berria = irakurriDatuak(k.getId(), k);

        // Erregistroa bere posizioan berridazten da
        AusazkoFitxategia.aldatu(f, berria);
        System.out.println("Erregistroa aldatu da.");
    }

    /**  Ezabatu gabeko erregistro guztiak zerrendatzen ditu. */
    static void zerrendatuGuztiak(File f) throws IOException {
        System.out.println("\n--- ERREGISTRO GUZTIAK ---");
        zerrendaInprimatu(f, k -> k.getId() > 0, "Ez dago erregistrorik.", "erregistro.");
    }

    // ===================== LAGUNTZAILEAK =====================

    /**
     * Baldintza betetzen duten erregistroak taula batean inprimatzen ditu: lehenengo
     * zutabeen izenak eta gero erregistroak. Hiru zerrendek (hitza, ezabatuak eta guztiak)
     * erabiltzen dute, kodea ez errepikatzeko; baldintza eta mezuak parametro gisa jasotzen ditu.
     * @param baldintza zein erregistro erakutsi
     * @param hutsikMezua ezer aurkitzen ez bada erakusteko mezua
     * @param amaierakoTestua kopuruaren ondoren idazten dena (adib. "erregistro.")
     */
    static void zerrendaInprimatu(File f, Predicate<Kontzertua> baldintza, String hutsikMezua,
            String amaierakoTestua) throws IOException {
        // lehenengo zenbatu egiten dut, goiburua erregistroak badaude bakarrik ateratzeko
        int kop = AusazkoFitxategia.korritu(f, baldintza, k -> { });
        if (kop == 0) {
            System.out.println(hutsikMezua);
            return;
        }
        System.out.println(Kontzertua.goiburua());
        AusazkoFitxategia.korritu(f, baldintza, k -> System.out.println(k));
        System.out.println(kop + " " + amaierakoTestua);
    }

    /**
     * Kontzertu baten eremuak teklatutik irakurtzen ditu (kodea izan ezik).
     * Gehitzeko eta aldatzeko erabiltzen dut, kodea bi aldiz ez idazteko.
     * @param kodea erregistroari jarriko zaion kodea
     * @param lehenetsia oraingo datuak (ENTER = mantendu), edo null erregistro berria bada
     */
    static Kontzertua irakurriDatuak(int kodea, Kontzertua lehenetsia) {
        boolean berria = (lehenetsia == null);
        String taldea = Sarrera.irakurriTestua("Taldea: ", berria ? null : lehenetsia.getTaldea(),
                AusazkoFitxategia.TALDEA_KARAKTEREAK);
        LocalDate dia = Sarrera.irakurriData("Eguna (uuuu-hh-ee): ", berria ? null : lehenetsia.getDia());
        LocalTime hora = Sarrera.irakurriOrdua("Ordua (oo:mm): ", berria ? null : lehenetsia.getHora());
        double taquilla = Sarrera.irakurriErreala("Taquilla prezioa: ", berria ? null : lehenetsia.getTaquilla());
        double precio = Sarrera.irakurriErreala("Prezioa: ", berria ? null : lehenetsia.getPrecio());
        boolean agortuta = Sarrera.irakurriBaiEz("Sarrerak agortuta? ", berria ? null : lehenetsia.isAgortuta());
        return new Kontzertua(kodea, taldea, dia, hora, taquilla, precio, agortuta);
    }
}
