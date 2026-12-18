package com.ikasle.b10igorecyclerview;

public class Elemento {
    private String tituloa;
    private String deskribapena;
    private int irudiResId;

    public Elemento(String tituloa, String deskribapena, int irudiResId) {
        this.tituloa = tituloa;
        this.deskribapena = deskribapena;
        this.irudiResId = irudiResId;
    }

    public String getTituloa() {
        return tituloa;
    }

    public String getDeskribapena() {
        return deskribapena;
    }

    public int getIrudiResId() {
        return irudiResId;
    }
}