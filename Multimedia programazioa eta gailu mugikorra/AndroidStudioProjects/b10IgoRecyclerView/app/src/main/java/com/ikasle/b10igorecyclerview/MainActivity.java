package com.ikasle.b10igorecyclerview;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Elemento> datuak = new ArrayList<>();
        datuak.add(new Elemento(getString(R.string.elementua_1_izena), getString(R.string.elementua_1_desk), R.mipmap.ic_launcher));
        datuak.add(new Elemento(getString(R.string.elementua_2_izena), getString(R.string.elementua_2_desk), R.mipmap.ic_launcher));
        datuak.add(new Elemento(getString(R.string.elementua_3_izena), getString(R.string.elementua_3_desk), R.mipmap.ic_launcher));
        datuak.add(new Elemento(getString(R.string.elementua_4_izena), getString(R.string.elementua_4_desk), R.mipmap.ic_launcher));

        ElementoAdapter adapter = new ElementoAdapter(datuak, (elementua, posizioa) ->
                Toast.makeText(
                        MainActivity.this,
                        "Sakatu duzu: " + elementua.getTituloa() + " (" + (posizioa + 1) + ")",
                        Toast.LENGTH_SHORT
                ).show()
        );
        recyclerView.setAdapter(adapter);
    }
}