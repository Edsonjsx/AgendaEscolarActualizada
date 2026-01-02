package com.sise.agendaescolar.grupo04.views.docente;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.sise.agendaescolar.grupo04.R;
import com.sise.agendaescolar.grupo04.database.DatabaseHelper;
import com.sise.agendaescolar.grupo04.model.Docente;

public class EditDocenteActivity extends AppCompatActivity{

    EditText etNombre, etTelefono, etCorreo;
    Button btnActualizar, btnCancelar;
    DatabaseHelper db;
    int docenteId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_docente);
        // ⬆️ usa el nombre real de tu XML

        // UI (IDs EXACTOS de tu layout)
        etNombre = findViewById(R.id.editTextNombre);
        etTelefono = findViewById(R.id.editTextTelefono);
        etCorreo = findViewById(R.id.editTextEmail);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelar = findViewById(R.id.btnCancelar);

        // DB
        db = new DatabaseHelper(this);

        // Recibir datos del intent
        docenteId = getIntent().getIntExtra("id", -1);
        etNombre.setText(getIntent().getStringExtra("nombre"));
        etTelefono.setText(getIntent().getStringExtra("telefono"));
        etCorreo.setText(getIntent().getStringExtra("correo"));

        // Eventos
        btnActualizar.setOnClickListener(v -> actualizarDocente());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void actualizarDocente() {
        String nombre = etNombre.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();

        // Validación básica
        if (nombre.isEmpty()) {
            etNombre.setError("El nombre es obligatorio");
            return;
        }

        if (telefono.isEmpty()) {
            etTelefono.setError("El teléfono es obligatorio");
            return;
        }

        Docente docente = new Docente(
                docenteId,
                nombre,
                correo,
                telefono
        );

        int filas = db.updateDocente(docente);

        if (filas > 0) {
            Toast.makeText(this, "Docente actualizado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar docente", Toast.LENGTH_SHORT).show();
        }
    }
}
