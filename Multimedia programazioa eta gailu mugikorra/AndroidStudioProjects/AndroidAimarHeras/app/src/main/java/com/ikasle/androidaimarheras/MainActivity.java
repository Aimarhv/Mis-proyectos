package com.ikasle.androidaimarheras;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    // Bigarren pantailara datuak bidaltzeko gakoak
    public static final String EXTRA_IZENA = "izena";
    public static final String EXTRA_ABIZENA1 = "abizena1";
    public static final String EXTRA_ABIZENA2 = "abizena2";

    private EditText etIzena, etAbizena1, etAbizena2, etJaioturtea;
    private TextView tvMezua;
    private Button btnHurrengoa, btnHustu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Osagaiak lotu
        etIzena = findViewById(R.id.etIzena);
        etAbizena1 = findViewById(R.id.etAbizena1);
        etAbizena2 = findViewById(R.id.etAbizena2);
        etJaioturtea = findViewById(R.id.etJaioturtea);
        tvMezua = findViewById(R.id.tvMezua);
        btnHurrengoa = findViewById(R.id.btnHurrengoa);
        btnHustu = findViewById(R.id.btnHustu);

        btnHurrengoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hurrengoa();
            }
        });

        btnHustu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                kontrolak_hustu();
            }
        });
    }

    private void hurrengoa() {
        String izena = etIzena.getText().toString().trim();
        String abizena1 = etAbizena1.getText().toString().trim();
        String abizena2 = etAbizena2.getText().toString().trim();
        String urteaTestua = etJaioturtea.getText().toString().trim();

        // Eremu guztiak beteta egon behar dira
        if (izena.isEmpty() || abizena1.isEmpty() || abizena2.isEmpty() || urteaTestua.isEmpty()) {
            tvMezua.setText(R.string.erroreadatuakfalta);
            return;
        }

        // Urtea zenbaki osoa izan behar da
        int jaiotzeurtea;
        try {
            jaiotzeurtea = Integer.parseInt(urteaTestua);
        } catch (NumberFormatException e) {
            tvMezua.setText(R.string.erroreaurtea);
            return;
        }

        // Urtea > 1900 eta ez uneko urtea baino handiagoa (adina negatiboa izango litzateke)
        int adina = kalkulatuAdina(jaiotzeurtea);
        if (jaiotzeurtea <= 1900 || adina < 0) {
            tvMezua.setText(R.string.erroreaurtea);
            return;
        }

        // Adina 18 eta 65 artean egon behar da
        if (adina < 18 || adina > 65) {
            tvMezua.setText(R.string.erroreaadina);
            return;
        }

        // Dena zuzen egoten bada hurrengo pantailara pasa datuekin
        tvMezua.setText("");
        Intent intent = new Intent(this, MainActivity2.class);
        intent.putExtra(EXTRA_IZENA, izena);
        intent.putExtra(EXTRA_ABIZENA1, abizena1);
        intent.putExtra(EXTRA_ABIZENA2, abizena2);
        startActivity(intent);
    }

    // Adina kalkulatzen du (urteak bakarrik)
    int kalkulatuAdina(int jaiotzeurtea) {
        try {
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            return year - jaiotzeurtea;
        } catch (Exception e) {
            return -1;
        }
    }

    // Eremu guztiak garbitu
    void kontrolak_hustu() {
        etIzena.setText("");
        etAbizena1.setText("");
        etAbizena2.setText("");
        etJaioturtea.setText("");
        tvMezua.setText("");
        etIzena.requestFocus();
    }
}