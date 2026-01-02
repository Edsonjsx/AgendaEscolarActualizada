package com.sise.agendaescolar.grupo04.views.apunte;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Apunte;
import com.sise.agendaescolar.grupo04.model.Curso;

import java.util.List;

public class EditApunteActivity extends AppCompatActivity {

    private EditText editTextTitulo;
    private EditText editTextContenido;
    private EditText editTextFecha;
    private Spinner spinnerCurso;
    private Button btnActualizar;
    private Button btnCancelar;

    private DatabaseHelper databaseHelper;
    private List<Curso> listaCursos;
    private int apunteId;
    private int cursoIdSeleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_apunte);

        // 🔙 Botón volver
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 🔹 Inicializar vistas
        editTextTitulo = findViewById(R.id.editTextTitulo);
        editTextContenido = findViewById(R.id.editTextContenido);
        editTextFecha = findViewById(R.id.editTextFecha);
        spinnerCurso = findViewById(R.id.spinnerCurso);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelar = findViewById(R.id.btnCancelar);

        databaseHelper = new DatabaseHelper(this);

        // 🔹 Obtener datos del Intent
        Intent intent = getIntent();
        if (intent == null) {
            Toast.makeText(this, "Error: No se recibieron datos", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        apunteId = intent.getIntExtra("apunte_id", -1);
        cursoIdSeleccionado = intent.getIntExtra("curso_id", -1);

        if (apunteId == -1) {
            Toast.makeText(this, "ID de apunte inválido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        editTextTitulo.setText(intent.getStringExtra("apunte_titulo"));
        editTextContenido.setText(intent.getStringExtra("apunte_contenido"));
        editTextFecha.setText(intent.getStringExtra("apunte_fecha"));

        // 🔹 Cargar cursos en Spinner
        cargarCursos();

        btnActualizar.setOnClickListener(v -> updateApunte());
        btnCancelar.setOnClickListener(v -> finish());
    }

    // ================= CARGAR CURSOS =================
    private void cargarCursos() {
        listaCursos = databaseHelper.getAllCursos();

        ArrayAdapter<Curso> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                listaCursos
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurso.setAdapter(adapter);

        // 🔹 Seleccionar curso actual
        for (int i = 0; i < listaCursos.size(); i++) {
            if (listaCursos.get(i).getId() == cursoIdSeleccionado) {
                spinnerCurso.setSelection(i);
                break;
            }
        }
    }

    // ================= ACTUALIZAR APUNTE =================
    private void updateApunte() {
        String titulo = editTextTitulo.getText().toString().trim();
        String contenido = editTextContenido.getText().toString().trim();
        String fecha = editTextFecha.getText().toString().trim();

        if (titulo.isEmpty()) {
            editTextTitulo.setError("El título es obligatorio");
            return;
        }

        if (contenido.isEmpty()) {
            editTextContenido.setError("El contenido es obligatorio");
            return;
        }

        Curso cursoSeleccionado =
                listaCursos.get(spinnerCurso.getSelectedItemPosition());

        Apunte apunte = new Apunte(
                apunteId,
                titulo,
                contenido,
                fecha,
                cursoSeleccionado
        );

        int rows = databaseHelper.updateApunte(apunte);

        if (rows > 0) {
            setResult(RESULT_OK);
            Toast.makeText(this, "Apunte actualizado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar el apunte", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}