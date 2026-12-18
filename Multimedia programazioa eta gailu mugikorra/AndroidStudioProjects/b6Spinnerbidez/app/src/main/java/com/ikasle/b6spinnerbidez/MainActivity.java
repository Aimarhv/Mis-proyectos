package com.ikasle.b6spinnerbidez;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spHizkuntzak;
    private TextView tvEsaldia;
    private String[] esaldiak;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spHizkuntzak = findViewById(R.id.spHizkuntzak);
        tvEsaldia = findViewById(R.id.tvEsaldia);

        // Esaldiak strings.xml-eko string-array-tik hartzen dira
        esaldiak = getResources().getStringArray(R.array.esaldiak);

        // Adaptadorea: hizkuntzen string-array-a Spinner-ean kargatu
        ArrayAdapter<CharSequence> adaptadorea = ArrayAdapter.createFromResource(
                this, R.array.hizkuntzak, android.R.layout.simple_spinner_item);
        adaptadorea.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spHizkuntzak.setAdapter(adaptadorea);

        // Hizkuntza aldatzean, esaldia aukeratutako hizkuntzan erakutsi
        spHizkuntzak.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia.setText(esaldiak[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvEsaldia.setText("");
            }
        });
    }
}
