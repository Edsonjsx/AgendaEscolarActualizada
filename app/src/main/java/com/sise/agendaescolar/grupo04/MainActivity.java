package com.sise.agendaescolar.grupo04;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;import android.content.Intent;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;


import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sise.agendaescolar.grupo04.adapter.MenuAdapter;
import com.sise.agendaescolar.grupo04.model.MenuOption;
import com.sise.agendaescolar.grupo04.views.curso.CursoActivity;
import com.sise.agendaescolar.grupo04.views.apunte.ApunteActivity;
import com.sise.agendaescolar.grupo04.views.curso.AddCursoActivity;
import com.sise.agendaescolar.grupo04.views.docente.AddDocenteActivity;
import com.sise.agendaescolar.grupo04.views.docente.EditDocenteActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvMenuHorizontal;
    private MenuAdapter menuAdapter;
    private FloatingActionButton fabPrincipal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Habilitar diseño de borde a borde
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Configurar Insets para que el contenido no choque con la barra de estado
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // 1. Inicializar Vistas (Asegúrate que estos IDs existan en activity_main.xml)
        rvMenuHorizontal = findViewById(R.id.rvMenuHorizontal);
        fabPrincipal = findViewById(R.id.fab);

        // 2. Crear las opciones del menú superior
        List<MenuOption> opciones = new ArrayList<>();
        // Nota: Asegúrate de tener estos iconos en res/drawable o cámbialos por los que tengas
        opciones.add(new MenuOption("Cursos", R.drawable.ic_school));
        opciones.add(new MenuOption("Horario", R.drawable.ic_schedule));
        opciones.add(new MenuOption("Apuntes", R.drawable.ic_notes));
        opciones.add(new MenuOption("Docentes", R.drawable.ic_person));

        // 3. Configurar el Adaptador
        // Usamos OnItemClickListener según la interfaz que definimos en tu MenuAdapter
        menuAdapter = new MenuAdapter(opciones, new MenuAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(MenuOption option) {
                switch (option.getTitulo()) {
                    case "Cursos":
                        // Abrir la lista de cursos
                        Intent intentCursos = new Intent(MainActivity.this, CursoActivity.class);
                        startActivity(intentCursos);
                        break;
                    case "Apuntes":
                        startActivity(new Intent(MainActivity.this, ApunteActivity.class));
                        break;
                    case "Docentes":
                        // Navegación a la carpeta views.docente
                        // Aquí puedes cambiarlo a una 'DocenteActivity' si la creas después
                        startActivity(new Intent(MainActivity.this, AddDocenteActivity.class));
                        break;
                    case "Horario":
                        Toast.makeText(MainActivity.this, "Próximamente: Horario", Toast.LENGTH_SHORT).show();
                        break;
                    default:
                        Toast.makeText(MainActivity.this, "Seleccionaste: " + option.getTitulo(), Toast.LENGTH_SHORT).show();
                        break;
                }
                // Animación de transición suave
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        // 4. Configurar RecyclerView en modo Horizontal
        rvMenuHorizontal.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvMenuHorizontal.setAdapter(menuAdapter);

        // 5. Configurar el Botón Flotante (FAB) para agregar curso directamente
        fabPrincipal.setOnClickListener(v -> {
            Intent intentAdd = new Intent(MainActivity.this, AddCursoActivity.class);
            startActivity(intentAdd);
        });

        // Cambiar el color de la barra de estado para que combine con el fondo oscuro
        getWindow().setStatusBarColor(Color.parseColor("#0F101E"));
    }
}