package com.sise.agendaescolar.grupo04.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.sise.agendaescolar.grupo04.model.Actividad;
import com.sise.agendaescolar.grupo04.model.Apunte;
import com.sise.agendaescolar.grupo04.model.Curso;
import com.sise.agendaescolar.grupo04.model.Docente;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String TAG = "DatabaseHelper";

    private static final String DATABASE_NAME = "agenda.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // =======================
    // TABLA DOCENTES
    // =======================
    private static final String TABLE_DOCENTES = "docentes";
    private static final String COLUMN_DOCENTE_ID = "id";
    private static final String COLUMN_DOCENTE_NOMBRE = "nombre";
    private static final String COLUMN_DOCENTE_CORREO = "correo";
    private static final String COLUMN_DOCENTE_TELEFONO = "telefono";

    private static final String CREATE_TABLE_DOCENTES =
            "CREATE TABLE " + TABLE_DOCENTES + " (" +
                    COLUMN_DOCENTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_DOCENTE_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_DOCENTE_CORREO + " TEXT, " +
                    COLUMN_DOCENTE_TELEFONO + " TEXT)";

    // =======================
    // TABLA CURSOS
    // =======================
    private static final String TABLE_CURSOS = "cursos";
    private static final String COLUMN_CURSO_ID = "id";
    private static final String COLUMN_CURSO_NOMBRE = "nombre";
    private static final String COLUMN_CURSO_DESCRIPCION = "descripcion";
    private static final String COLUMN_CURSO_DOCENTE = "docente";

    private static final String CREATE_TABLE_CURSOS =
            "CREATE TABLE " + TABLE_CURSOS + " (" +
                    COLUMN_CURSO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_CURSO_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_CURSO_DESCRIPCION + " TEXT, " +
                    COLUMN_CURSO_DOCENTE + " TEXT)";

    // =======================
    // TABLA ACTIVIDAD
    // =======================
    private static final String TABLE_ACTIVIDAD = "actividad";
    private static final String COLUMN_ACTIVIDAD_ID = "id";
    private static final String COLUMN_TITULO = "titulo";
    private static final String COLUMN_DESCRIPCION = "descripcion";
    private static final String COLUMN_FECHA = "fecha";
    private static final String COLUMN_TIPO = "tipo";
    private static final String COLUMN_CALIFICACION = "calificacion";
    private static final String COLUMN_ESTADO = "estado";
    private static final String COLUMN_CURSO = "curso";

    private static final String CREATE_TABLE_ACTIVIDAD =
            "CREATE TABLE " + TABLE_ACTIVIDAD + " (" +
                    COLUMN_ACTIVIDAD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_TITULO + " TEXT NOT NULL, " +
                    COLUMN_DESCRIPCION + " TEXT, " +
                    COLUMN_FECHA + " TEXT, " +
                    COLUMN_TIPO + " TEXT, " +
                    COLUMN_CALIFICACION + " REAL, " +
                    COLUMN_ESTADO + " TEXT, " +
                    COLUMN_CURSO + " TEXT)";

    // =======================
    // TABLA APUNTES (✔ FIX)
    // =======================
    private static final String TABLE_APUNTES = "apuntes";
    private static final String COLUMN_APUNTE_ID = "id";
    private static final String COLUMN_APUNTE_TITULO = "titulo";
    private static final String COLUMN_APUNTE_CONTENIDO = "contenido";
    private static final String COLUMN_APUNTE_FECHA = "fecha";
    private static final String COLUMN_APUNTE_CURSO_ID = "curso_id";

    private static final String CREATE_TABLE_APUNTES =
            "CREATE TABLE " + TABLE_APUNTES + " (" +
                    COLUMN_APUNTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_APUNTE_TITULO + " TEXT NOT NULL, " +
                    COLUMN_APUNTE_CONTENIDO + " TEXT, " +
                    COLUMN_APUNTE_FECHA + " TEXT, " +
                    COLUMN_APUNTE_CURSO_ID + " INTEGER, " +
                    "FOREIGN KEY(" + COLUMN_APUNTE_CURSO_ID + ") REFERENCES " +
                    TABLE_CURSOS + "(" + COLUMN_CURSO_ID + "))";

    // =======================
    // CREATE / UPGRADE
    // =======================
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_DOCENTES);
        db.execSQL(CREATE_TABLE_CURSOS);
        db.execSQL(CREATE_TABLE_ACTIVIDAD);
        db.execSQL(CREATE_TABLE_APUNTES);
        Log.d(TAG, "Base de datos creada correctamente");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APUNTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVIDAD);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CURSOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DOCENTES);
        onCreate(db);
    }

    // =======================
    // CRUD DOCENTE
    // =======================
    public long addDocente(Docente d) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_DOCENTE_NOMBRE, d.getNombre());
        v.put(COLUMN_DOCENTE_CORREO, d.getCorreo());
        v.put(COLUMN_DOCENTE_TELEFONO, d.getTelefono());
        long id = db.insert(TABLE_DOCENTES, null, v);
        db.close();
        return id;
    }

    public List<Docente> getAllDocentes() {
        List<Docente> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_DOCENTES, null);
        while (c.moveToNext()) {
            list.add(new Docente(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3)
            ));
        }
        c.close();
        db.close();
        return list;
    }
    // METODO UPDATE PARA DOCENTE
    public int updateDocente(Docente docente) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_DOCENTE_NOMBRE, docente.getNombre());
        values.put(COLUMN_DOCENTE_CORREO, docente.getCorreo());
        values.put(COLUMN_DOCENTE_TELEFONO, docente.getTelefono());

        int rowsAffected = db.update(
                TABLE_DOCENTES,
                values,
                COLUMN_DOCENTE_ID + "=?",
                new String[]{String.valueOf(docente.getId())}
        );

        db.close();
        Log.d(TAG, "Docente actualizado. Filas afectadas: " + rowsAffected);
        return rowsAffected;
    }

    // =======================
    // CRUD CURSO
    // =======================
    public long addCurso(Curso c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_CURSO_NOMBRE, c.getNombre());
        v.put(COLUMN_CURSO_DESCRIPCION, c.getDescripcion());
        v.put(COLUMN_CURSO_DOCENTE, c.getDocente());
        long id = db.insert(TABLE_CURSOS, null, v);
        db.close();
        return id;
    }

    public List<Curso> getAllCursos() {
        List<Curso> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_CURSOS, null);
        while (c.moveToNext()) {
            list.add(new Curso(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3)
            ));
        }
        c.close();
        db.close();
        return list;
    }

    public int updateCurso(Curso curso) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_CURSO_NOMBRE, curso.getNombre());
        values.put(COLUMN_CURSO_DESCRIPCION, curso.getDescripcion());
        values.put(COLUMN_CURSO_DOCENTE, curso.getDocente());

        int rows = db.update(
                TABLE_CURSOS,
                values,
                COLUMN_CURSO_ID + "=?",
                new String[]{String.valueOf(curso.getId())}
        );

        db.close();
        Log.d(TAG, "Curso actualizado. Filas afectadas: " + rows);
        return rows;
    }

    public void deleteCurso(int id) {
        SQLiteDatabase db = getWritableDatabase();

        db.delete(
                TABLE_CURSOS,
                COLUMN_CURSO_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        db.close();
        Log.d(TAG, "Curso eliminado con ID: " + id);
    }

    // =======================
    // CRUD APUNTES (✔ FIX)
    // =======================
    public long addApunte(Apunte a) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_APUNTE_TITULO, a.getTitulo());
        v.put(COLUMN_APUNTE_CONTENIDO, a.getContenido());
        v.put(COLUMN_APUNTE_FECHA, a.getFecha());
        v.put(COLUMN_APUNTE_CURSO_ID, a.getCurso().getId());
        long id = db.insert(TABLE_APUNTES, null, v);
        db.close();
        return id;
    }

    public List<Apunte> getAllApuntes() {
        List<Apunte> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT a.id, a.titulo, a.contenido, a.fecha, c.id, c.nombre " +
                        "FROM " + TABLE_APUNTES + " a " +
                        "JOIN " + TABLE_CURSOS + " c ON a.curso_id = c.id",
                null
        );

        while (c.moveToNext()) {
            Curso curso = new Curso();
            curso.setId(c.getInt(4));
            curso.setNombre(c.getString(5));

            Apunte a = new Apunte();
            a.setId(c.getInt(0));
            a.setTitulo(c.getString(1));
            a.setContenido(c.getString(2));
            a.setFecha(c.getString(3));
            a.setCurso(curso);

            list.add(a);
        }

        c.close();
        db.close();
        return list;
    }

    public int updateApunte(Apunte a) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(COLUMN_APUNTE_TITULO, a.getTitulo());
        v.put(COLUMN_APUNTE_CONTENIDO, a.getContenido());
        v.put(COLUMN_APUNTE_FECHA, a.getFecha());
        v.put(COLUMN_APUNTE_CURSO_ID, a.getCurso().getId());
        int rows = db.update(TABLE_APUNTES, v, "id=?", new String[]{String.valueOf(a.getId())});
        db.close();
        return rows;
    }

    public void deleteApunte(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_APUNTES, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
}