package com.ikasle.androidadibideaiii;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class UsuariosSQLiteHelper extends SQLiteOpenHelper {

    // Taula sortzeko SQL sententzia
    private static final String SQL_SORTU_TAULA =
            "CREATE TABLE Erabiltzaileak (kodea INTEGER PRIMARY KEY, izena TEXT)";

    public UsuariosSQLiteHelper(Context context, String izena,
                                SQLiteDatabase.CursorFactory factory, int bertsioa) {
        super(context, izena, factory, bertsioa);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Datu-basea lehen aldiz sortzean taula sortu eta proba-erregistroak sartu
        db.execSQL(SQL_SORTU_TAULA);
        for (int i = 1; i <= 5; i++) {
            db.execSQL("INSERT INTO Erabiltzaileak (kodea, izena) VALUES (" + i + ", 'erabiltzailea " + i + "')");
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int bertsioZaharra, int bertsioBerria) {
        // Bertsio berria dagoenean taula zaharra ezabatu eta berriz sortu
        db.execSQL("DROP TABLE IF EXISTS Usuarios");
        db.execSQL("DROP TABLE IF EXISTS Erabiltzaileak");
        onCreate(db);
    }
}
