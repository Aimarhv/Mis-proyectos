import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * Kontzertu baten datuak gordetzen dituen objektua (taulako erregistro bat).
 * Fitxategiko lerro bat ("id;taldea;dia;hora;taquilla;precio;agortuta") eta objektu baten
 * arteko bihurketak ere hemen daude.
 */
public class Kontzertua {

    private int id;
    private String taldea;
    private LocalDate dia;
    private LocalTime hora;
    private double taquilla;
    private double precio;
    private boolean agortuta; // eremu logikoa: sarrerak agortuta dauden ala ez

    // Eraikitzailea: erregistro bateko eremu guztiak jasotzen ditu
    public Kontzertua(int id, String taldea, LocalDate dia, LocalTime hora, double taquilla, double precio, boolean agortuta) {
        this.id = id;
        this.taldea = taldea;
        this.dia = dia;
        this.hora = hora;
        this.taquilla = taquilla;
        this.precio = precio;
        this.agortuta = agortuta;
    }

    // Getterrak
    public int getId() { return id; }
    public String getTaldea() { return taldea; }
    public LocalDate getDia() { return dia; }
    public LocalTime getHora() { return hora; }
    public double getTaquilla() { return taquilla; }
    public double getPrecio() { return precio; }
    public boolean isAgortuta() { return agortuta; }

    // Setterrak
    public void setId(int id) { this.id = id; }
    public void setTaldea(String taldea) { this.taldea = taldea; }
    public void setDia(LocalDate dia) { this.dia = dia; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public void setTaquilla(double taquilla) { this.taquilla = taquilla; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setAgortuta(boolean agortuta) { this.agortuta = agortuta; }

    /** Objektua fitxategiko lerro bihurtzen du (eremuak ";" bidez bereizita). */
    public String toLine() {
        return id + ";" + taldea + ";" + dia + ";" + hora + ";" + taquilla + ";" + precio + ";" + agortuta;
    }

    /**
     * Fitxategiko lerro bat objektu bihurtzen du.
     * 7 eremu ditu; lerro zaharrek 6 eremu dituzte (agortuta gabe), eta horiek "false" balioarekin irakurtzen dira.
     * @return Kontzertua, edo null lerroa okerra bada (eremu kopurua edo formatua)
     */
    public static Kontzertua fromLine(String lerroa) {
        if (lerroa == null) {
            return null;
        }
        String[] p = lerroa.split(";", -1);
        if (p.length != 6 && p.length != 7) {
            return null;
        }
        boolean agortuta = false;
        if (p.length == 7) {
            String b = p[6].trim();
            if (b.equals("true")) {
                agortuta = true;
            } else if (!b.equals("false")) {
                return null;
            }
        }
        try {
            return new Kontzertua(Integer.parseInt(p[0].trim()), p[1].trim(),
                    LocalDate.parse(p[2].trim()), LocalTime.parse(p[3].trim()),
                    Double.parseDouble(p[4].trim()), Double.parseDouble(p[5].trim()), agortuta);
        } catch (NumberFormatException | DateTimeParseException e) {
            return null;
        }
    }

    /** Zerrenda baten goiburua: zutabe bakoitzaren izenburua eta bereizle-lerroa. */
    public static String goiburua() {
        String izenburuak = String.format("%3s | %-48s | %-10s | %-5s | %9s | %9s | %-8s",
                "Id", "Taldea", "Data", "Ordua", "Taquilla", "Precio", "Agortuta");
        return izenburuak + "\n" + "-".repeat(izenburuak.length());
    }

    /** Erregistroa taulako lerro gisa (goiburuko zutabeekin lerrokatuta). */
    @Override
    public String toString() {
        return String.format("%3d | %-48s | %-10s | %-5s | %8.2f€ | %8.2f€ | %-8s",
                id, taldea, dia, hora, taquilla, precio, agortuta ? "Bai" : "Ez");
    }

    /** Erregistro bakar bat erakusteko: eremu bakoitza bere izenburuarekin. */
    public String xehetasunak() {
        return "Id:        " + id + "\n"
                + "Taldea:    " + taldea + "\n"
                + "Data:      " + dia + "\n"
                + "Ordua:     " + hora + "\n"
                + String.format("Taquilla:  %.2f€%n", taquilla)
                + String.format("Precio:    %.2f€%n", precio)
                + "Agortuta:  " + (agortuta ? "Bai" : "Ez");
    }
}
