import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Kontzertu baten datuak gordetzen dituen objektua (taulako erregistro bat).
 * Mota guztietako eremuak daude: int, String, LocalDate, LocalTime, double eta boolean (agortuta).
 */
public class Kontzertua {

    private int id;
    private String taldea;
    private LocalDate dia;
    private LocalTime hora;
    private double taquilla;
    private double precio;
    private boolean agortuta;   // eremu logikoa: sarrerak agortuta dauden ala ez

    // Taula formatuan erakusteko zutabeak (goiburuak eta lerroak formatu bera erabiltzen dute)
    private static final String FORMATUA = "%5s | %-48s | %-10s | %-5s | %8s | %8s | %-8s";

    // Eraikitzailea: erregistro bateko eremu guztiak jasotzen ditu
    public Kontzertua(int id, String taldea, LocalDate dia, LocalTime hora, double taquilla, double precio,
            boolean agortuta) {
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

    /** Taularen goiburua: zutabe bakoitzaren izena eta azpian marra bat. */
    public static String goiburua() {
        String izenburuak = String.format(FORMATUA, "KODEA", "TALDEA", "EGUNA", "ORDUA", "TAQUILLA", "PRECIO",
                "AGORTUTA");
        return izenburuak + System.lineSeparator() + "-".repeat(izenburuak.length());
    }

    // Pantailan erakusteko formatua, goiburuaren zutabe berdinetan
    // (ezabatutako erregistroek id negatiboa dute, -N)
    @Override
    public String toString() {
        return String.format(FORMATUA, id, taldea, dia, hora, String.format("%.2f", taquilla),
                String.format("%.2f", precio), agortuta ? "Bai" : "Ez");
    }
}
