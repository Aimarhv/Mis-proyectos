package com.ikasle.b8zerrendaoptimizatua;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvEsaldia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView lvHizkuntzak = findViewById(R.id.lvHizkuntzak);
        tvEsaldia = findViewById(R.id.tvEsaldia);

        Idiomas[] datuak = Idiomas.lortuDenak();   // 30 hizkuntza
        lvHizkuntzak.setAdapter(new AdapterIdiomas(this, datuak));

        lvHizkuntzak.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Idiomas aukeratua = (Idiomas) parent.getItemAtPosition(position);
                tvEsaldia.setText(aukeratua.getEsaldia());
            }
        });
    }
}
