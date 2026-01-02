package com.sise.agendaescolar.grupo04.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.model.Apunte;

import java.util.List;
public class ApunteAdapter extends ArrayAdapter<Apunte>{

    private Context context;
    private List<Apunte> apuntes;
    private OnApunteActionListener listener;

    // 🔹 Interface para editar y eliminar
    public interface OnApunteActionListener {
        void onEditApunte(Apunte apunte);
        void onDeleteApunte(Apunte apunte);
    }

    public ApunteAdapter(Context context, List<Apunte> apuntes, OnApunteActionListener listener) {
        super(context, 0, apuntes);
        this.context = context;
        this.apuntes = apuntes;
        this.listener = listener;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_apunte, parent, false);

            holder = new ViewHolder();
            holder.tvTitulo = convertView.findViewById(R.id.tvTitulo);
            holder.tvFecha = convertView.findViewById(R.id.tvFecha);
            holder.tvCurso = convertView.findViewById(R.id.tvCurso);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        final Apunte apunte = apuntes.get(position);

        // 🔹 Setear datos
        holder.tvTitulo.setText(apunte.getTitulo());
        holder.tvFecha.setText("Fecha: " + apunte.getFecha());
        holder.tvCurso.setText("Curso: " + apunte.getCurso());

        // 🔹 Editar
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditApunte(apunte);
            }
        });

        // 🔹 Eliminar
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteApunte(apunte);
            }
        });

        return convertView;
    }

    // 🔹 ViewHolder (MISMO patrón que el profe)
    static class ViewHolder {
        TextView tvTitulo;
        TextView tvFecha;
        TextView tvCurso;
        ImageButton btnEdit;
        ImageButton btnDelete;
    }

    // 🔹 Actualizar lista
    public void updateApuntes(List<Apunte> newApuntes) {
        this.apuntes.clear();
        this.apuntes.addAll(newApuntes);
        notifyDataSetChanged();
    }
}
