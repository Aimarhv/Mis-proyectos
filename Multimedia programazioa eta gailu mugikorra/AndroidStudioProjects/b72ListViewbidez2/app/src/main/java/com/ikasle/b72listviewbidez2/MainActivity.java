package com.ikasle.b72listviewbidez2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final Itzulpena[] datuak = new Itzulpena[]{
            new Itzulpena("Gaztelania", "No hay sábado sin sol, ni mofeta sin olor"),
            new Itzulpena("Euskara", "Ez dago larunbatik eguzkirik gabe, ezta mofetarik usainik gabe"),
            new Itzulpena("Ingelesa", "There is no Saturday without sun, nor skunk without smell"),
            new Itzulpena("Alemana", "Es gibt keinen Samstag ohne Sonne und kein Stinktier ohne Geruch"),
            new Itzulpena("Norvegiera", "Det finnes ingen lørdag uten sol, og ingen stinkdyr uten lukt")
    };

    private TextView tvEsaldia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView lvHizkuntzak = findViewById(R.id.lvHizkuntzak);
        tvEsaldia = findViewById(R.id.tvEsaldia);

        AdaptadorItzulpenak adaptadorea = new AdaptadorItzulpenak(this, datuak);
        lvHizkuntzak.setAdapter(adaptadorea);

        lvHizkuntzak.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Itzulpena aukeratua = (Itzulpena) parent.getItemAtPosition(position);
                tvEsaldia.setText(aukeratua.getEsaldia());
            }
        });
    }
}
