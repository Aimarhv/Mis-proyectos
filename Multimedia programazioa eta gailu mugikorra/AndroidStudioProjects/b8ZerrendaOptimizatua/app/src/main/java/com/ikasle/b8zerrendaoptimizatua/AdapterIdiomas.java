package com.ikasle.b8zerrendaoptimizatua;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

// Adaptadore optimizatua:
//  1) convertView berrerabiltzen da -> listado.xml ez da "inflate" egiten scroll bakoitzean.
//  2) ViewHolder-ak TextView-en erreferentziak gordetzen ditu -> findViewById ez da errepikatzen.
public class AdapterIdiomas extends ArrayAdapter<Idiomas> {

    private final Idiomas[] datuak;
    private final LayoutInflater inflater;

    public AdapterIdiomas(Context context, Idiomas[] datuak) {
        super(context, R.layout.listado, datuak);
        this.datuak = datuak;
        this.inflater = LayoutInflater.from(context);
    }

    // Elementu baten bistak gordetzeko klasea
    static class ViewHolder {
        TextView tvHizkuntza;
        TextView tvItzulpena;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            // Lehen aldia: layout-a inflate egin eta ViewHolder-a sortu
            convertView = inflater.inflate(R.layout.listado, parent, false);
            holder = new ViewHolder();
            holder.tvHizkuntza = convertView.findViewById(R.id.tvHizkuntza);
            holder.tvItzulpena = convertView.findViewById(R.id.tvItzulpena);
            convertView.setTag(holder);
        } else {
            // Bista berrerabili: ViewHolder-a tag-etik berreskuratu
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tvHizkuntza.setText(datuak[position].getHizkuntza());
        holder.tvItzulpena.setText(datuak[position].getEsaldia());

        return convertView;
    }
}
