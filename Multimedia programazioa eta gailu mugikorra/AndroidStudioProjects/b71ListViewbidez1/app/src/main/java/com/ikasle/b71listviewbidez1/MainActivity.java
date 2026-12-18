package com.ikasle.b71listviewbidez1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView lvHizkuntzak;
    private TextView tvEsaldia;
    private String[] hizkuntzak;
    private String[] esaldiak;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvHizkuntzak = findViewById(R.id.lvHizkuntzak);
        tvEsaldia = findViewById(R.id.tvEsaldia);

        hizkuntzak = getResources().getStringArray(R.array.hizkuntzak);
        esaldiak = getResources().getStringArray(R.array.esaldiak);

        // Adaptadore sinplea: elementu bakoitzeko testu bat
        ArrayAdapter<String> adaptadorea = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, hizkuntzak);
        lvHizkuntzak.setAdapter(adaptadorea);

        // Hizkuntza bat sakatzean, bere esaldia beheko TextView-ean
        lvHizkuntzak.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia.setText(esaldiak[position]);
            }
        });
    }
}
