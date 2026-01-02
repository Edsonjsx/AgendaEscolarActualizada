package com.sise.agendaescolar.grupo04.views.apunte;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.sise.agendaescolar.grupo04.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sise.agendaescolar.grupo04.adapter.ApunteAdapter;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Apunte;

import java.util.ArrayList;
import java.util.List;


public class ApunteActivity extends AppCompatActivity
        implements ApunteAdapter.OnApunteActionListener{

    private static final int REQUEST_CODE_ADD_APUNTE = 1;
    private static final int REQUEST_CODE_EDIT_APUNTE = 2;

    private ListView listViewApuntes;
    private EditText editTextBuscar;
    private FloatingActionButton fabAddApunte;

    private DatabaseHelper databaseHelper;
    private ApunteAdapter apunteAdapter;
    private List<Apunte> apunteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apunte);

        listViewApuntes = findViewById(R.id.listViewApuntes);
        editTextBuscar = findViewById(R.id.editTextBuscar);
        fabAddApunte = findViewById(R.id.fabAddApunte);

        databaseHelper = new DatabaseHelper(this);

        cargarApuntes();

        // 👉 AQUÍ VA EL startActivity
        fabAddApunte.setOnClickListener(v -> {
            Intent intent = new Intent(ApunteActivity.this, AddApunteActivity.class);
            startActivityForResult(intent, REQUEST_CODE_ADD_APUNTE);
        });

        editTextBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                buscarApuntes(s.toString());
            }
        });

        listViewApuntes.setOnItemClickListener((parent, view, position, id) -> {
            Apunte apunte = apunteList.get(position);
            mostrarDetalle(apunte);
        });
    }

    private void cargarApuntes() {
        apunteList = databaseHelper.getAllApuntes();
        if (apunteList == null) apunteList = new ArrayList<>();

        apunteAdapter = new ApunteAdapter(this, apunteList, this);
        listViewApuntes.setAdapter(apunteAdapter);
    }

    private void buscarApuntes(String texto) {
        if (texto.isEmpty()) {
            apunteList = databaseHelper.getAllApuntes();
        } else {
            apunteList = databaseHelper.getAllApuntes();
        }
        apunteAdapter.updateApuntes(apunteList);
    }

    private void mostrarDetalle(Apunte apunte) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(apunte.getTitulo());

        builder.setMessage(
                "Curso: " + apunte.getCurso() + "\n" +
                        "Fecha: " + apunte.getFecha() + "\n\n" +
                        apunte.getContenido()
        );

        builder.setPositiveButton("Cerrar", null);
        builder.setNeutralButton("Editar", (d, w) -> onEditApunte(apunte));
        builder.show();
    }

    @Override
    public void onEditApunte(Apunte apunte) {
        if (apunte == null) {
            Toast.makeText(this, "Apunte inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(ApunteActivity.this, EditApunteActivity.class);
        intent.putExtra("apunte_id", apunte.getId());
        intent.putExtra("apunte_titulo", apunte.getTitulo());
        intent.putExtra("apunte_contenido", apunte.getContenido());
        intent.putExtra("apunte_fecha", apunte.getFecha());
        intent.putExtra("apunte_curso", apunte.getCurso().getNombre());

        startActivityForResult(intent, REQUEST_CODE_EDIT_APUNTE);
    }

    @Override
    public void onDeleteApunte(Apunte apunte) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Eliminar este apunte?")
                .setPositiveButton("Eliminar", (d, w) -> {
                    databaseHelper.deleteApunte(apunte.getId());
                    cargarApuntes();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            cargarApuntes();
        }
    }

}