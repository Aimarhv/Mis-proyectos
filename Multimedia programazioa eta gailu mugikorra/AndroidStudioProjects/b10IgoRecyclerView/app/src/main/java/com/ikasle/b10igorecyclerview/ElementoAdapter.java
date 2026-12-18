package com.ikasle.b10igorecyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ElementoAdapter extends RecyclerView.Adapter<ElementoAdapter.ViewHolder> {

    public interface OnElementoClickListener {
        void onElementoClick(Elemento elementua, int posizioa);
    }

    private List<Elemento> elementuZerrenda;
    private OnElementoClickListener listener;

    public ElementoAdapter(List<Elemento> elementuZerrenda, OnElementoClickListener listener) {
        this.elementuZerrenda = elementuZerrenda;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View bista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_elemento_adapter, parent, false);
        return new ViewHolder(bista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Elemento unekoa = elementuZerrenda.get(position);
        holder.txtTitulo.setText(unekoa.getTituloa());
        holder.txtDescripcion.setText(unekoa.getDeskribapena());
        holder.imgElemento.setImageResource(unekoa.getIrudiResId());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onElementoClick(unekoa, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return elementuZerrenda.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtDescripcion;
        ImageView imgElemento;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
            imgElemento = itemView.findViewById(R.id.imgElemento);
        }
    }
}