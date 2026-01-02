package com.sise.agendaescolar.grupo04.views.docente;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Docente;

public class AddDocenteActivity extends AppCompatActivity{


    private EditText editTextNombre;
    private EditText editTextTelefono;
    private EditText editTextCorreo;
    private Button btnGuardar;
    private Button btnCancelar;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_docente);

        try {

            // Flecha de retroceso en el ActionBar
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

            // Vincular XML con Java
            editTextNombre = findViewById(R.id.editTextNombre);
            editTextTelefono = findViewById(R.id.editTextTelefono);
            editTextCorreo = findViewById(R.id.editTextCorreo);
            btnGuardar = findViewById(R.id.btnGuardar);
            btnCancelar = findViewById(R.id.btnCancelar);

            databaseHelper = new DatabaseHelper(this);

            btnGuardar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        saveDocente();
                    } catch (Exception e) {
                        Toast.makeText(AddDocenteActivity.this,
                                "Error al guardar: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }
            });

            btnCancelar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

        } catch (Exception e) {
            Toast.makeText(this,
                    "Error al inicializar: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void saveDocente() {
        try {
            String nombre = editTextNombre.getText().toString().trim();
            String telefono = editTextTelefono.getText().toString().trim();
            String correo = editTextCorreo.getText().toString().trim();

            // Validaciones (igual que tu profe)
            if (nombre.isEmpty()) {
                editTextNombre.setError("El nombre es obligatorio");
                editTextNombre.requestFocus();
                return;
            }

            if (telefono.isEmpty()) {
                editTextTelefono.setError("El teléfono es obligatorio");
                editTextTelefono.requestFocus();
                return;
            }

            // Crear objeto Docente
            Docente docente = new Docente(nombre, correo, telefono);

            long id = databaseHelper.addDocente(docente);

            if (id > 0) {
                setResult(RESULT_OK);
                Toast.makeText(this,
                        "Docente guardado exitosamente",
                        Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this,
                        "Error al guardar el docente",
                        Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this,
                    "Error: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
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
