package com.tayra.app.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.tayra.app.model.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoRepository extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "tayra.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "productos";

    public ProductoRepository(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_NAME + " (" +
                "codigo TEXT PRIMARY KEY COLLATE NOCASE, " +
                "nombre TEXT NOT NULL, " +
                "categoria TEXT NOT NULL, " +
                "precio REAL NOT NULL, " +
                "cantidad INTEGER NOT NULL)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Aquí se implementarán futuras actualizaciones de la base de datos.
    }

    public boolean agregar(Producto producto) {
        if (buscarPorCodigo(producto.getCodigo()) != null) {
            return false;
        }

        ContentValues valores = new ContentValues();
        valores.put("codigo", producto.getCodigo());
        valores.put("nombre", producto.getNombre());
        valores.put("categoria", producto.getCategoria());
        valores.put("precio", producto.getPrecio());
        valores.put("cantidad", producto.getCantidad());

        long resultado = getWritableDatabase().insert(TABLE_NAME, null, valores);
        return resultado != -1;
    }

    public List<Producto> obtenerTodos() {
        List<Producto> productos = new ArrayList<>();

        try (Cursor cursor = getReadableDatabase().query(
                TABLE_NAME, null, null, null, null, null, "nombre ASC")) {

            while (cursor.moveToNext()) {
                productos.add(new Producto(
                        cursor.getString(cursor.getColumnIndexOrThrow("codigo")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("categoria")),
                        cursor.getDouble(cursor.getColumnIndexOrThrow("precio")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("cantidad"))
                ));
            }
        }

        return productos;
    }

    public Producto buscarPorCodigo(String codigo) {
        try (Cursor cursor = getReadableDatabase().query(
                TABLE_NAME,
                null,
                "codigo = ? COLLATE NOCASE",
                new String[]{codigo},
                null, null, null)) {

            if (cursor.moveToFirst()) {
                return new Producto(
                        cursor.getString(cursor.getColumnIndexOrThrow("codigo")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("categoria")),
                        cursor.getDouble(cursor.getColumnIndexOrThrow("precio")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("cantidad"))
                );
            }
        }

        return null;
    }


    public boolean actualizarExistencias(String codigo, int cantidadRecibida) {
        if (cantidadRecibida <= 0) {
            return false;
        }

        Producto producto = buscarPorCodigo(codigo);

        if (producto == null) {
            return false;
        }

        ContentValues valores = new ContentValues();
        valores.put("cantidad", producto.getCantidad() + cantidadRecibida);

        int filas = getWritableDatabase().update(
                TABLE_NAME,
                valores,
                "codigo = ? COLLATE NOCASE",
                new String[]{codigo}
        );

        return filas > 0;
    }
    public int obtenerTotalProductos() {
        try (Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_NAME, null)) {
            return cursor.moveToFirst() ? cursor.getInt(0) : 0;
        }
    }
}