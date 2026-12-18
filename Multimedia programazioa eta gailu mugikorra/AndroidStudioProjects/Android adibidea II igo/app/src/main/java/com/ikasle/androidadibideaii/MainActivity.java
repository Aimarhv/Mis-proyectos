package com.ikasle.androidadibideaii;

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

        // Datu-basea ireki (lehen aldian sortu egingo da)
        UsuariosSQLiteHelper helper = new UsuariosSQLiteHelper(this, "DBErabiltzaileak", null, 3);
        db = helper.getWritableDatabase();

        btnTxertatu.setOnClickListener(v -> txertatu());
        btnEguneratu.setOnClickListener(v -> eguneratu());
        btnEzabatu.setOnClickListener(v -> ezabatu());

        erakutsiErregistroak();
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
        erakutsiErregistroak();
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
        erakutsiErregistroak();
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
        erakutsiErregistroak();
    }

    // Taulako erregistro guztiak pantailan erakutsi, emaitza egiaztatzeko
    private void erakutsiErregistroak() {
        StringBuilder sb = new StringBuilder();
        Cursor c = db.rawQuery("SELECT kodea, izena FROM Erabiltzaileak ORDER BY kodea", null);
        if (c.moveToFirst()) {
            do {
                sb.append(c.getInt(0)).append(" - ").append(c.getString(1)).append("\n");
            } while (c.moveToNext());
        } else {
            sb.append(getString(R.string.datuak_hutsik));
        }
        c.close();
        tvZerrenda.setText(sb.toString());
    }

    @Override
    protected void onDestroy() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroy();
    }
}
