package com.sise.agendaescolar.grupo04.views.curso;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.adapter.CursoAdapter;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Curso;

import java.util.List;

public class CursoActivity extends AppCompatActivity {

    RecyclerView recyclerCursos;
    FloatingActionButton fabAgregar;
    CursoAdapter adapter;
    DatabaseHelper db;
    List<Curso> listaCursos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_curso);

        recyclerCursos = findViewById(R.id.recyclerCursos);
        fabAgregar = findViewById(R.id.fabAgregarCurso);

        recyclerCursos.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);

        fabAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(CursoActivity.this, AddCursoActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarCursos();
    }

    private void cargarCursos() {
        // Obtenemos la lista actualizada de la base de datos
        listaCursos = db.getAllCursos();

        // OPTIMIZACIÓN: Si el adapter ya existe, solo actualizamos los datos.
        // Esto evita el "parpadeo" blanco al recargar la vista.
        if (adapter == null) {
            adapter = new CursoAdapter(this, listaCursos, new CursoAdapter.OnCursoClickListener() {
                @Override
                public void onCursoClick(Curso curso) {
                    // Abrir edición con una transición suave
                    Intent intent = new Intent(CursoActivity.this, EditCursoActivity.class);
                    intent.putExtra("id", curso.getId());
                    intent.putExtra("nombre", curso.getNombre());
                    intent.putExtra("descripcion", curso.getDescripcion());
                    intent.putExtra("docente", curso.getDocente());
                    startActivity(intent);
                    // Opcional: animación de entrada
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                }

                @Override
                public void onCursoDelete(Curso curso) {
                    // Usamos el diálogo moderno de Material Design
                    mostrarDialogEliminar(curso);
                }
            });

            recyclerCursos.setAdapter(adapter);
        } else {
            // Debes crear este método en tu CursoAdapter para actualizar la lista sin recrear todo
            adapter.actualizarLista(listaCursos);
            adapter.notifyDataSetChanged();
        }

        // Si la lista está vacía, podrías mostrar un mensaje de "No hay cursos"
        // para que la pantalla no se vea totalmente negra.
    }

//    private void cargarCursos() {
//        listaCursos = db.getAllCursos();
//
//        adapter = new CursoAdapter(this, listaCursos, new CursoAdapter.OnCursoClickListener() {
//
//            // 👉 EDITAR
//            @Override
//            public void onCursoClick(Curso curso) {
//                Intent intent = new Intent(CursoActivity.this, EditCursoActivity.class);
//                intent.putExtra("id", curso.getId());
//                intent.putExtra("nombre", curso.getNombre());
//                intent.putExtra("descripcion", curso.getDescripcion());
//                intent.putExtra("docente", curso.getDocente());
//                startActivity(intent);
//            }
//
//            // 👉 ELIMINAR (BOTÓN)
//            @Override
//            public void onCursoDelete(Curso curso) {
//                mostrarDialogEliminar(curso);
//            }
//        });
//
//        recyclerCursos.setAdapter(adapter);
//    }

    private void mostrarDialogEliminar(Curso curso) {
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("¿Eliminar curso?")
                .setMessage("Se borrarán todos los apuntes de " + curso.getNombre())
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    db.deleteApunte(curso.getId());
                    cargarCursos();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
