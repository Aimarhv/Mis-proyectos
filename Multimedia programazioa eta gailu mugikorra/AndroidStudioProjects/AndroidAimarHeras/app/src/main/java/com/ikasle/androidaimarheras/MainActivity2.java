package com.ikasle.androidaimarheras;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private RadioGroup rgSemeAlabak;
    private EditText etDirusarrerak;
    private TextView tvEmaitza;
    private Button btnErabakia, btnHustu2, btnIrten;

    private String izenOsoa = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Osagaiak lotu
        rgSemeAlabak = findViewById(R.id.rgSemeAlabak);
        etDirusarrerak = findViewById(R.id.etDirusarrerak);
        tvEmaitza = findViewById(R.id.tvEmaitza);
        btnErabakia = findViewById(R.id.btnErabakia);
        btnHustu2 = findViewById(R.id.btnHustu2);
        btnIrten = findViewById(R.id.btnIrten);

        // Lehen pantailatik datuak jaso eta izen osoa osatu
        String izena = getIntent().getStringExtra(MainActivity.EXTRA_IZENA);
        String abizena1 = getIntent().getStringExtra(MainActivity.EXTRA_ABIZENA1);
        String abizena2 = getIntent().getStringExtra(MainActivity.EXTRA_ABIZENA2);
        izenOsoa = izena + " " + abizena1 + " " + abizena2;

        btnErabakia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                erabakia();
            }
        });

        btnHustu2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                kontrolak_hustu();
            }
        });

        // Aplikazio osoa itxi (pantaila guztiak)
        btnIrten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }

    private void erabakia() {
        int hautatutakoa = rgSemeAlabak.getCheckedRadioButtonId();
        String dirusarreraTestua = etDirusarrerak.getText().toString().trim();

        // Seme-alabak edo diru-sarrerak falta badira, ez da eskaera prozesatzen
        if (hautatutakoa == -1 || dirusarreraTestua.isEmpty()) {
            tvEmaitza.setText(R.string.erroreadatuakfalta2);
            return;
        }

        double dirusarrera;
        try {
            dirusarrera = Double.parseDouble(dirusarreraTestua);
        } catch (NumberFormatException e) {
            tvEmaitza.setText(R.string.erroreadatuakfalta2);
            return;
        }

        // Hautatutako aukeratik seme-alaba kopurua lortu
        int semekopurua;
        if (hautatutakoa == R.id.rbSemeAlabaBat) {
            semekopurua = 1;
        } else if (hautatutakoa == R.id.rbSemeAlabaBiEdoGehiago) {
            semekopurua = 2;
        } else {
            semekopurua = 0;
        }

        // Eskaera ebaluatu eta emaitza pantailan erakutsi
        boolean onartua = eskaeraEbaluatu(semekopurua, dirusarrera);
        String emaitza = getString(onartua ? R.string.emaitzaonartua : R.string.emaitzaatzera);
        tvEmaitza.setText(getString(R.string.emaitzaeskaera, izenOsoa, emaitza));
    }

    // Laguntza ematen bada true, bestela false:
    // <= 9000 €, edo <= 20000 € eta seme-alaba 1+, edo <= 30000 € eta seme-alaba 2+
    boolean eskaeraEbaluatu(int semekopurua, double dirusarrera) {
        if (dirusarrera <= 9000) {
            return true;
        } else if (dirusarrera <= 20000) {
            return semekopurua >= 1;
        } else if (dirusarrera <= 30000) {
            return semekopurua > 1;
        }
        return false;
    }

    // Pantaila garbitu du, aukeraketa, diru-sarrerak eta emaitza
    void kontrolak_hustu() {
        rgSemeAlabak.clearCheck();
        etDirusarrerak.setText("");
        tvEmaitza.setText("");
    }
}