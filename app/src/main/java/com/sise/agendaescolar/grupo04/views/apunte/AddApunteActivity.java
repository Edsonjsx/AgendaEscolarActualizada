package com.sise.agendaescolar.grupo04.views.apunte;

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

public class AddApunteActivity extends AppCompatActivity {

    private EditText editTextTitulo;
    private EditText editTextContenido;
    private EditText editTextFecha;
    private Spinner spinnerCurso;
    private Button btnGuardar;
    private Button btnCancelar;

    private DatabaseHelper databaseHelper;
    private List<Curso> listaCursos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_apunte);

        try {
            // 🔙 Botón volver
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

            // 🔹 Inicializar vistas
            editTextTitulo = findViewById(R.id.editTextTitulo);
            editTextContenido = findViewById(R.id.editTextContenido);
            editTextFecha = findViewById(R.id.editTextFecha);
            spinnerCurso = findViewById(R.id.spinnerCurso);
            btnGuardar = findViewById(R.id.btnGuardar);
            btnCancelar = findViewById(R.id.btnCancelar);

            // 🔹 Base de datos
            databaseHelper = new DatabaseHelper(this);

            // 🔹 Cargar cursos en el Spinner
            cargarCursos();

            // 🔹 Guardar
            btnGuardar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    saveApunte();
                }
            });

            // 🔹 Cancelar
            btnCancelar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, "Error al inicializar: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    // ================== CARGAR CURSOS ==================
    private void cargarCursos() {
        listaCursos = databaseHelper.getAllCursos(); // método de tu BD

        if (listaCursos == null || listaCursos.isEmpty()) {
            Toast.makeText(this, "No hay cursos registrados", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayAdapter<Curso> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                listaCursos
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurso.setAdapter(adapter);
    }

    // ================== GUARDAR APUNTE ==================
    private void saveApunte() {
        try {
            String titulo = editTextTitulo.getText().toString().trim();
            String contenido = editTextContenido.getText().toString().trim();
            String fecha = editTextFecha.getText().toString().trim();

            // 🔹 Validaciones
            if (titulo.isEmpty()) {
                editTextTitulo.setError("El título es obligatorio");
                editTextTitulo.requestFocus();
                return;
            }

            if (contenido.isEmpty()) {
                editTextContenido.setError("El contenido es obligatorio");
                editTextContenido.requestFocus();
                return;
            }

            if (spinnerCurso.getSelectedItemPosition() == -1) {
                Toast.makeText(this, "Seleccione un curso", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔹 Curso seleccionado
            Curso cursoSeleccionado =
                    listaCursos.get(spinnerCurso.getSelectedItemPosition());

            // 🔹 Crear apunte
            Apunte apunte = new Apunte(titulo, contenido, fecha, cursoSeleccionado);

            // 🔹 Guardar en BD
            long id = databaseHelper.addApunte(apunte);

            if (id > 0) {
                setResult(RESULT_OK);
                Toast.makeText(this, "Apunte guardado correctamente", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al guardar el apunte", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    // ================== BOTÓN BACK ==================
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}