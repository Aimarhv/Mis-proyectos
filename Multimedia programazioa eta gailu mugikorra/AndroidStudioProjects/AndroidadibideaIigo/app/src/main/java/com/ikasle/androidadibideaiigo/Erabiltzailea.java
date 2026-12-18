package com.ikasle.androidadibideaiigo;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Erabiltzaileak")
public class Erabiltzailea {
    @PrimaryKey
    public int kodea;

    @ColumnInfo(name = "izena")
    public String izena;

    public Erabiltzailea(int kodea, String izena) {
        this.kodea = kodea;
        this.izena = izena;
    }
}
