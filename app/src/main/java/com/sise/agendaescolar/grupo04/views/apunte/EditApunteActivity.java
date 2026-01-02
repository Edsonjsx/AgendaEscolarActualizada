package com.sise.agendaescolar.grupo04.views.apunte;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Apunte;

public class EditApunteActivity extends AppCompatActivity{

    private EditText editTextTitulo;
    private EditText editTextContenido;
    private EditText editTextFecha;
    private EditText editTextCurso;
    private Button btnActualizar;
    private Button btnCancelar;

    private DatabaseHelper databaseHelper;
    private int apunteId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_apunte);

        // 🔹 Botón volver
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 🔹 Inicializar vistas
        editTextTitulo = findViewById(R.id.editTextTitulo);
        editTextContenido = findViewById(R.id.editTextContenido);
        editTextFecha = findViewById(R.id.editTextFecha);
        editTextCurso = findViewById(R.id.editTextCurso);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelar = findViewById(R.id.btnCancelar);

        // 🔹 Base de datos
        databaseHelper = new DatabaseHelper(this);

        // 🔹 Obtener datos del Intent
        Intent intent = getIntent();
        if (intent == null) {
            Toast.makeText(this, "Error: No se recibieron datos", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        apunteId = intent.getIntExtra("apunte_id", -1);

        if (apunteId == -1) {
            Toast.makeText(this, "Error: ID de apunte inválido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String titulo = intent.getStringExtra("apunte_titulo");
        String contenido = intent.getStringExtra("apunte_contenido");
        String fecha = intent.getStringExtra("apunte_fecha");
        String curso = intent.getStringExtra("apunte_curso");

        // 🔹 Mostrar datos actuales
        if (titulo != null) editTextTitulo.setText(titulo);
        if (contenido != null) editTextContenido.setText(contenido);
        if (fecha != null) editTextFecha.setText(fecha);
        if (curso != null) editTextCurso.setText(curso);

        // 🔹 Botón actualizar
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateApunte();
            }
        });

        // 🔹 Botón cancelar
        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void updateApunte() {
        String titulo = editTextTitulo.getText().toString().trim();
        String contenido = editTextContenido.getText().toString().trim();
        String fecha = editTextFecha.getText().toString().trim();
        String curso = editTextCurso.getText().toString().trim();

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

        if (curso.isEmpty()) {
            editTextCurso.setError("El curso es obligatorio");
            editTextCurso.requestFocus();
            return;
        }

        // 🔹 Apunte actualizado
        Apunte apunte = new Apunte(apunteId, titulo, contenido, fecha, curso);

        // 🔹 Actualizar en BD
        int rowsAffected = databaseHelper.updateApunte(apunte);

        if (rowsAffected > 0) {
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
