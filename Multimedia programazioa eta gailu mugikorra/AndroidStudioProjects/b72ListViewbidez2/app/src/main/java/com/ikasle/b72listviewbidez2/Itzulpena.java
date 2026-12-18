package com.ikasle.b72listviewbidez2;

// Zerrendako elementu bakoitzaren datuak: hizkuntza eta itzulitako esaldia
public class Itzulpena {

    private final String hizkuntza;
    private final String esaldia;

    public Itzulpena(String hizkuntza, String esaldia) {
        this.hizkuntza = hizkuntza;
        this.esaldia = esaldia;
    }

    public String getHizkuntza() {
        return hizkuntza;
    }

    public String getEsaldia() {
        return esaldia;
    }
}
