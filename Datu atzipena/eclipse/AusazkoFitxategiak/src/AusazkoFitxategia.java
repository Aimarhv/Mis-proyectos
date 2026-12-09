import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Ausazko atzipeneko fitxategiaren (RandomAccessFile) eragiketa guztiak.
 * Eragiketa guztiak fitxategiaren gainean zuzenean egiten dira (ez da ArrayList-ik erabiltzen).
 *
 * Fitxategiaren egitura:
 *   [ GOIBURUA: 32 karaktere = 64 byte ] [ erregistroa 1 ] [ erregistroa 2 ] ...
 *
 * Erregistro bakoitzak 133 byte hartzen ditu:
 *   id (int, 4) + taldea (50 karaktere, 100) + dia (long, 8) + hora (int, 4)
 *   + taquilla (double, 8) + precio (double, 8) + agortuta (boolean, 1)
 *
 * N identifikatzailea duen erregistroa N. posizioan dago:
 *   posizioa (byte) = GOIBURU_TAMAINA + (N - 1) * ERREGISTRO_TAMAINA
 * Ezabatze logikoa: id-a -N bihurtzen da, gainerako eremuak berdin geratzen dira.
 *
 * Metodoek IOException jaurtitzen dute; deitzen duenak (Main) kudeatzen ditu erroreak.
 */
public class AusazkoFitxategia {

    // Fitxategi motaren eta bertsioaren identifikazioa (goiburuan gordetzen da)
    public static final String MOTA = "Kontzertuak-Ausazkoa";
    // 2.0: eremu logikoa (agortuta) gehitu da; erregistroaren tamaina aldatu denez 1.0 fitxategiak ez dira onartzen
    public static final String BERTSIOA = "2.0";
    public static final String GOIBURUA = MOTA + " " + BERTSIOA;

    // Tamainak byte-tan
    public static final int GOIBURU_KARAKTEREAK = 32;
    public static final int GOIBURU_TAMAINA = GOIBURU_KARAKTEREAK * 2;
    public static final int TALDEA_KARAKTEREAK = 50;
    public static final int ERREGISTRO_TAMAINA = 4 + TALDEA_KARAKTEREAK * 2 + 8 + 4 + 8 + 8 + 1; // 133 (boolean = 1 byte)

    // ===================== GOIBURUA =====================

    /** Fitxategiaren hasieran goiburua idazten du (luzera finkoa). */
    private static void goiburuaIdatzi(RandomAccessFile file) throws IOException {
        StringBuffer buffer = new StringBuffer(GOIBURUA);
        buffer.setLength(GOIBURU_KARAKTEREAK);
        file.seek(0);
        file.writeChars(buffer.toString());
    }

    /** Fitxategiaren lehen eremua GOIBURUA den egiaztatzen du (mota eta bertsioa). */
    public static boolean goiburuaZuzenaDa(File f) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(f, "r")) {
            if (file.length() < GOIBURU_TAMAINA) {
                return false; // laburregia
            }
            char[] kar = new char[GOIBURU_KARAKTEREAK];
            file.seek(0);
            for (int i = 0; i < kar.length; i++) {
                kar[i] = file.readChar();
            }
            return new String(kar).trim().equals(GOIBURUA);
        }
    }

    /** Tamaina koherentea den egiaztatzen du: goiburua + erregistro osoak. */
    public static boolean tamainaZuzenaDa(File f) {
        long soberakina = f.length() - GOIBURU_TAMAINA;
        return soberakina >= 0 && soberakina % ERREGISTRO_TAMAINA == 0;
    }

    // ===================== SORTU / BETE / HUSTU =====================

    /** Fitxategia sortzen du (edo hustu egiten du), goiburua bakarrik utziz. */
    public static void sortuHutsik(File f) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(f, "rw")) {
            file.setLength(0); // aurreko edukia ezabatu
            goiburuaIdatzi(file);
        }
    }

    /** Fitxategia taulako datuekin betetzen du. Aurreko edukia galdu egiten da. */
    public static void bete(File f, Kontzertua[] taula) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(f, "rw")) {
            file.setLength(0);
            goiburuaIdatzi(file);
            for (Kontzertua k : taula) {
                // id-ak posizioa adierazten duenez, positiboa izan behar du
                if (k.getId() <= 0) {
                    throw new IOException("Taulako kodea okerra (" + k.getId() + "): positiboa izan behar du.");
                }
                erregistroaIdatzi(file, k); // bere id-aren posizioan
            }
        }
    }

    // ===================== ERREGISTROAK IRAKURRI / IDATZI =====================

    /** N id-a duen erregistroaren hasierako posizioa (byte-tan). */
    private static long posizioa(int id) {
        return GOIBURU_TAMAINA + (long) (id - 1) * ERREGISTRO_TAMAINA;
    }

    /** Fitxategiko erregistro kopurua, ezabatuak barne (fitxategiaren tamainatik kalkulatzen da). */
    private static int erregistroKopurua(RandomAccessFile file) throws IOException {
        return (int) ((file.length() - GOIBURU_TAMAINA) / ERREGISTRO_TAMAINA);
    }

    /** Uneko posiziotik erregistro bat irakurtzen du. */
    private static Kontzertua erregistroaIrakurri(RandomAccessFile file) throws IOException {
        int id = file.readInt();
        char[] taldea = new char[TALDEA_KARAKTEREAK];
        for (int i = 0; i < taldea.length; i++) {
            taldea[i] = file.readChar();
        }
        long egunak = file.readLong();
        int segundoak = file.readInt();
        double taquilla = file.readDouble();
        double precio = file.readDouble();
        boolean agortuta = file.readBoolean();   // eremu logikoa, azkena (idazten den ordena berean)
        try {
            return new Kontzertua(id, new String(taldea).trim(), LocalDate.ofEpochDay(egunak),
                    LocalTime.ofSecondOfDay(segundoak), taquilla, precio, agortuta);
        } catch (DateTimeException e) {
            throw new IOException("Erregistro hondatua (data edo ordu okerra), id: " + id);
        }
    }

    /** Erregistroa bere posizioan idazten du (k.getId() erabiliz; ezabatuta badago, balio absolutua). */
    private static void erregistroaIdatzi(RandomAccessFile file, Kontzertua k) throws IOException {
        file.seek(posizioa(Math.abs(k.getId())));
        file.writeInt(k.getId());
        StringBuffer buffer = new StringBuffer(k.getTaldea());
        buffer.setLength(TALDEA_KARAKTEREAK); // luzera finkoa
        file.writeChars(buffer.toString());
        file.writeLong(k.getDia().toEpochDay());
        file.writeInt(k.getHora().toSecondOfDay());
        file.writeDouble(k.getTaquilla());
        file.writeDouble(k.getPrecio());
        file.writeBoolean(k.isAgortuta());       // 1 byte
    }

    // ===================== KONTSULTAK =====================

    /**
     * Kodea emanda erregistroa zuzenean irakurtzen du (aurrekoak zeharkatu gabe).
     * @return erregistroa (ezabatuta badago, id negatiboarekin), edo null fitxategian ez badago
     */
    public static Kontzertua bilatu(File f, int kodea) throws IOException {
        if (kodea <= 0) {
            return null;
        }
        try (RandomAccessFile file = new RandomAccessFile(f, "r")) {
            long pos = posizioa(kodea);
            if (pos + ERREGISTRO_TAMAINA > file.length()) {
                return null; // fitxategiaren kanpoan dago: ez da existitzen
            }
            file.seek(pos);
            Kontzertua k = erregistroaIrakurri(file);
            if (Math.abs(k.getId()) != kodea) {
                throw new IOException("Erregistro hondatua: " + kodea + ". posizioan beste id bat dago.");
            }
            return k;
        }
    }

    /**
     * Fitxategia zeharkatzen du; baldintza betetzen duten erregistroekin ekintza egiten du.
     * Erregistroak banan-banan irakurtzen dira fitxategitik (ez da zerrendarik osatzen).
     * @return baldintza bete duten erregistro kopurua
     */
    public static int korritu(File f, Predicate<Kontzertua> baldintza, Consumer<Kontzertua> ekintza) throws IOException {
        int kop = 0;
        try (RandomAccessFile file = new RandomAccessFile(f, "r")) {
            int guztira = erregistroKopurua(file);
            file.seek(GOIBURU_TAMAINA);
            for (int i = 0; i < guztira; i++) {
                Kontzertua k = erregistroaIrakurri(file);
                if (baldintza.test(k)) {
                    ekintza.accept(k);
                    kop++;
                }
            }
        }
        return kop;
    }

    // ===================== EZABATU / GEHITU / ALDATU =====================

    /**
     * Ezabatze logikoa: erregistroaren id-a -N bihurtzen da, gainerako eremuak ez dira aldatzen.
     * Lehen ez zen egiaztatzen erregistroa existitzen zen; orain bai, fitxategitik kanpo ez idazteko.
     * @return false erregistroa ez badago edo jada ezabatuta badago
     */
    public static boolean ezabatu(File f, int kodea) throws IOException {
        Kontzertua k = bilatu(f, kodea);
        if (k == null || k.getId() < 0) {
            return false;
        }
        try (RandomAccessFile file = new RandomAccessFile(f, "rw")) {
            file.seek(posizioa(kodea));
            file.writeInt(-kodea);
        }
        return true;
    }

    /**
     * Erregistro berria gehitzen du. Kodea ahalik eta txikiena da: ezabatutako lehen
     * erregistroaren kodea berrerabiltzen da; ez badago, azkenaren ondorengoa.
     * @return erregistroari esleitutako kodea
     */
    public static int gehitu(File f, Kontzertua berria) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(f, "rw")) {
            int guztira = erregistroKopurua(file);
            int kodea = guztira + 1; // ezabaturik ez badago, amaieran
            for (int i = 1; i <= guztira; i++) {
                file.seek(posizioa(i));
                if (file.readInt() < 0) { // lehen hutsunea aurkitu da
                    kodea = i;
                    break;
                }
            }
            berria.setId(kodea);
            erregistroaIdatzi(file, berria);
            return kodea;
        }
    }

    /** Lehendik dagoen erregistro bat (k.getId() id-arekin) berridazten du. */
    public static void aldatu(File f, Kontzertua k) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(f, "rw")) {
            erregistroaIdatzi(file, k);
        }
    }
}
