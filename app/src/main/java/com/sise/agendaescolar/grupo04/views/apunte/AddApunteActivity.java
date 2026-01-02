package com.sise.agendaescolar.grupo04.views.apunte;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Apunte;

public class AddApunteActivity extends AppCompatActivity{

    private EditText editTextTitulo;
    private EditText editTextContenido;
    private EditText editTextFecha;
    private EditText editTextCurso;
    private Button btnGuardar;
    private Button btnCancelar;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_apunte);

        try {
            // 🔹 Botón volver
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

            // 🔹 Inicializar vistas
            editTextTitulo = findViewById(R.id.editTextTitulo);
            editTextContenido = findViewById(R.id.editTextContenido);
            editTextFecha = findViewById(R.id.editTextFecha);
            editTextCurso = findViewById(R.id.editTextCurso);
            btnGuardar = findViewById(R.id.btnGuardar);
            btnCancelar = findViewById(R.id.btnCancelar);

            // 🔹 Base de datos
            databaseHelper = new DatabaseHelper(this);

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

    private void saveApunte() {
        try {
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

            // 🔹 Crear apunte
            Apunte apunte = new Apunte(titulo, contenido, fecha, curso);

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

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
