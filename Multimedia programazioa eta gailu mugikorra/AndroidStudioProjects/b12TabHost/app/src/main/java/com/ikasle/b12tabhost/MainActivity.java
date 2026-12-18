package com.ikasle.b12tabhost;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TabHost;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ---------- TabHost: 4 erlaitz ----------
        TabHost tabs = findViewById(android.R.id.tabhost);
        tabs.setup();

        TabHost.TabSpec spec = tabs.newTabSpec("mitab1");
        spec.setContent(R.id.tab1);
        spec.setIndicator("SPINNER");
        tabs.addTab(spec);

        spec = tabs.newTabSpec("mitab2");
        spec.setContent(R.id.tab2);
        spec.setIndicator("LISTVIEW 1");
        tabs.addTab(spec);

        spec = tabs.newTabSpec("mitab3");
        spec.setContent(R.id.tab3);
        spec.setIndicator("LISTVIEW 2");
        tabs.addTab(spec);

        spec = tabs.newTabSpec("mitab4");
        spec.setContent(R.id.tab4);
        spec.setIndicator("GRIDVIEW");
        tabs.addTab(spec);

        tabs.setCurrentTab(0);

        final String[] hizkuntzak = getResources().getStringArray(R.array.hizkuntzak);
        final String[] esaldiak = getResources().getStringArray(R.array.esaldiak);

        // ---------- 1. erlaitza: Spinner (b6) ----------
        Spinner spHizkuntzak = findViewById(R.id.spHizkuntzak);
        final TextView tvEsaldia1 = findViewById(R.id.tvEsaldia1);

        ArrayAdapter<CharSequence> adaptadoreaSpinner = ArrayAdapter.createFromResource(
                this, R.array.hizkuntzak, android.R.layout.simple_spinner_item);
        adaptadoreaSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spHizkuntzak.setAdapter(adaptadoreaSpinner);
        spHizkuntzak.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia1.setText(esaldiak[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvEsaldia1.setText("");
            }
        });

        // ---------- 2. erlaitza: ListView 1. bertsioa (b7.1) ----------
        ListView lvHizkuntzak1 = findViewById(R.id.lvHizkuntzak1);
        final TextView tvEsaldia2 = findViewById(R.id.tvEsaldia2);

        ArrayAdapter<String> adaptadorea1 = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, hizkuntzak);
        lvHizkuntzak1.setAdapter(adaptadorea1);
        lvHizkuntzak1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia2.setText(esaldiak[position]);
            }
        });

        // ---------- 3. erlaitza: ListView 2. bertsioa (b7.2) ----------
        ListView lvHizkuntzak2 = findViewById(R.id.lvHizkuntzak2);
        final TextView tvEsaldia3 = findViewById(R.id.tvEsaldia3);

        Itzulpena[] datuak = new Itzulpena[hizkuntzak.length];
        for (int i = 0; i < hizkuntzak.length; i++) {
            datuak[i] = new Itzulpena(hizkuntzak[i], esaldiak[i]);
        }
        AdaptadorItzulpenak adaptadorea2 = new AdaptadorItzulpenak(this, datuak);
        lvHizkuntzak2.setAdapter(adaptadorea2);
        lvHizkuntzak2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Itzulpena aukeratua = (Itzulpena) parent.getItemAtPosition(position);
                tvEsaldia3.setText(aukeratua.getEsaldia());
            }
        });

        // ---------- 4. erlaitza: GridView (b9) ----------
        GridView gvHizkuntzak = findViewById(R.id.gvHizkuntzak);
        final TextView tvEsaldia4 = findViewById(R.id.tvEsaldia4);

        ArrayAdapter<String> adaptadoreaGrid = new ArrayAdapter<>(
                this, R.layout.listado_grid, R.id.tvHizkuntza, Datuak.GRID_HIZKUNTZAK);
        gvHizkuntzak.setAdapter(adaptadoreaGrid);
        gvHizkuntzak.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia4.setText(Datuak.GRID_ESALDIAK[position]);
            }
        });
    }
}
