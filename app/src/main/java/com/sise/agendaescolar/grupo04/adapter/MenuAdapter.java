package com.sise.agendaescolar.grupo04.adapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.model.MenuOption;
import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.ViewHolder>{
private List<MenuOption> opciones;
private OnItemClickListener listener;

// Interfaz para manejar los clics desde la MainActivity
public interface OnItemClickListener {
    void onItemClick(MenuOption option);
}

public MenuAdapter(List<MenuOption> opciones, OnItemClickListener listener) {
    this.opciones = opciones;
    this.listener = listener;
}

@NonNull
@Override
public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_menu, parent, false);
    return new ViewHolder(view);
}

@Override
public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    MenuOption option = opciones.get(position);
    holder.txtTitle.setText(option.getTitulo());
    holder.imgIcon.setImageResource(option.getIcono());

    // Manejar el clic
    holder.itemView.setOnClickListener(v -> {
        if (listener != null) {
            listener.onItemClick(option);
        }
    });
}

@Override
public int getItemCount() {
    return opciones.size();
}

public static class ViewHolder extends RecyclerView.ViewHolder {
    ImageView imgIcon;
    TextView txtTitle;

    public ViewHolder(@NonNull View itemView) {
        super(itemView);
        imgIcon = itemView.findViewById(R.id.imgIcon);
        txtTitle = itemView.findViewById(R.id.txtTitle);
    }
}}





