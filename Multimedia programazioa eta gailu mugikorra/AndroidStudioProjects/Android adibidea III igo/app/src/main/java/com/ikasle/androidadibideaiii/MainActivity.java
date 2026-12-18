package com.ikasle.androidadibideaiii;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etKodea, etIzena;
    private TextView tvZerrenda;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etKodea = findViewById(R.id.etKodea);
        etIzena = findViewById(R.id.etIzena);
        tvZerrenda = findViewById(R.id.tvZerrenda);
        Button btnTxertatu = findViewById(R.id.btnTxertatu);
        Button btnEguneratu = findViewById(R.id.btnEguneratu);
        Button btnEzabatu = findViewById(R.id.btnEzabatu);
        Button btnKontsultatu = findViewById(R.id.btnKontsultatu);

        // Datu-basea ireki (lehen aldian sortu egingo da)
        UsuariosSQLiteHelper helper = new UsuariosSQLiteHelper(this, "DBErabiltzaileak", null, 1);
        db = helper.getWritableDatabase();

        btnTxertatu.setOnClickListener(v -> txertatu());
        btnEguneratu.setOnClickListener(v -> eguneratu());
        btnEzabatu.setOnClickListener(v -> ezabatu());
        btnKontsultatu.setOnClickListener(v -> kontsultatu());
    }

    // insert() metodoa: ContentValues bidez
    private void txertatu() {
        String kodea = etKodea.getText().toString().trim();
        String izena = etIzena.getText().toString().trim();
        if (TextUtils.isEmpty(kodea) || TextUtils.isEmpty(izena)) {
            Toast.makeText(this, R.string.bete_eremuak, Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues erregistroBerria = new ContentValues();
        erregistroBerria.put("kodea", kodea);
        erregistroBerria.put("izena", izena);

        long emaitza = db.insert("Erabiltzaileak", null, erregistroBerria);
        if (emaitza == -1) {
            Toast.makeText(this, R.string.txertatu_errorea, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, R.string.txertatuta, Toast.LENGTH_SHORT).show();
        }
    }

    // update() metodoa: WHERE baldintza eta '?' argumentuekin
    private void eguneratu() {
        String kodea = etKodea.getText().toString().trim();
        String izena = etIzena.getText().toString().trim();
        if (TextUtils.isEmpty(kodea) || TextUtils.isEmpty(izena)) {
            Toast.makeText(this, R.string.bete_eremuak, Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues balioak = new ContentValues();
        balioak.put("izena", izena);

        String[] args = new String[]{kodea};
        int kopurua = db.update("Erabiltzaileak", balioak, "kodea=?", args);
        Toast.makeText(this, getString(R.string.eguneratuta, kopurua), Toast.LENGTH_SHORT).show();
    }

    // delete() metodoa: WHERE baldintza eta '?' argumentuekin
    private void ezabatu() {
        String kodea = etKodea.getText().toString().trim();
        if (TextUtils.isEmpty(kodea)) {
            Toast.makeText(this, R.string.bete_kodea, Toast.LENGTH_SHORT).show();
            return;
        }

        String[] args = new String[]{kodea};
        int kopurua = db.delete("Erabiltzaileak", "kodea=?", args);
        Toast.makeText(this, getString(R.string.ezabatuta, kopurua), Toast.LENGTH_SHORT).show();
    }

    // query() metodoa: taulako erregistro guztiak berreskuratu eta Kurtsorea zeharkatu
    private void kontsultatu() {
        String[] eremuak = new String[]{"kodea", "izena"};

        // WHERE, GROUP BY eta HAVING gabe; kodearen arabera ordenatuta
        Cursor c = db.query("Erabiltzaileak", eremuak, null, null, null, null, "kodea");

        StringBuilder sb = new StringBuilder();

        // Ziurtatu gutxienez erregistro bat dagoela
        if (c.moveToFirst()) {
            // Kurtsorea zeharkatu erregistro gehiago ez dagoen arte
            do {
                String kodea = c.getString(0);
                String izena = c.getString(1);
                sb.append(kodea).append(" - ").append(izena).append("\n");
            } while (c.moveToNext());
        } else {
            sb.append(getString(R.string.datuak_hutsik));
        }

        int guztira = c.getCount();
        c.close();

        tvZerrenda.setText(sb.toString());
        Toast.makeText(this, getString(R.string.kontsulta_emaitza, guztira), Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroy();
    }
}
