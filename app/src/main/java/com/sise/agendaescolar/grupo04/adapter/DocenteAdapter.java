package com.sise.agendaescolar.grupo04.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.model.Docente;

import java.util.List;

public class DocenteAdapter  extends ArrayAdapter<Docente>{


    private Context context;
    private List<Docente> docentes;
    private OnDocenteActionListener listener;

    // INTERFAZ PARA EDITAR Y ELIMINAR
    public interface OnDocenteActionListener {
        void onEditDocente(Docente docente);
        void onDeleteDocente(Docente docente);
    }

    public DocenteAdapter(Context context, List<Docente> docentes, OnDocenteActionListener listener) {
        super(context, 0, docentes);
        this.context = context;
        this.docentes = docentes;
        this.listener = listener;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_docente, parent, false);

            holder = new ViewHolder();
            holder.tvNombre = convertView.findViewById(R.id.tvNombre);
            holder.tvCorreo = convertView.findViewById(R.id.tvCorreo);
            holder.tvTelefono = convertView.findViewById(R.id.tvTelefono);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        final Docente docente = docentes.get(position);

        // SETEAR DATOS
        holder.tvNombre.setText(docente.getNombre());
        holder.tvCorreo.setText("Correo: " + docente.getCorreo());
        holder.tvTelefono.setText("Tel: " + docente.getTelefono());

        // BOTÓN EDITAR
        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEditDocente(docente);
                }
            }
        });

        // BOTÓN ELIMINAR
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onDeleteDocente(docente);
                }
            }
        });

        return convertView;
    }

    // VIEW HOLDER (MISMO PATRÓN QUE TU PROFE)
    static class ViewHolder {
        TextView tvNombre;
        TextView tvCorreo;
        TextView tvTelefono;
        ImageButton btnEdit;
        ImageButton btnDelete;
    }

    // ACTUALIZAR LISTA
    public void updateDocentes(List<Docente> newDocentes) {
        this.docentes.clear();
        this.docentes.addAll(newDocentes);
        notifyDataSetChanged();
    }




}
