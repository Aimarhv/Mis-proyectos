package com.ikasle.b72listviewbidez2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

// Adaptadore pertsonalizatua (1. bertsioa, optimizatu gabea):
// elementu bakoitzean listado.xml layout-a "inflate" egiten da.
public class AdaptadorItzulpenak extends ArrayAdapter<Itzulpena> {

    private final Itzulpena[] datuak;

    public AdaptadorItzulpenak(Context context, Itzulpena[] datuak) {
        super(context, R.layout.listado, datuak);
        this.datuak = datuak;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View item = inflater.inflate(R.layout.listado, parent, false);

        TextView tvHizkuntza = item.findViewById(R.id.tvHizkuntza);
        TextView tvItzulpena = item.findViewById(R.id.tvItzulpena);

        tvHizkuntza.setText(datuak[position].getHizkuntza());
        tvItzulpena.setText(datuak[position].getEsaldia());

        return item;
    }
}
