package com.tayra.app.modules.inventory;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.tayra.app.data.ProductoRepository;
import com.tayra.app.model.Producto;

public class InventoryActivity extends Activity {

    private ProductoRepository repositorio;
    private EditText codigo, nombre, categoria, precio, cantidad;
    private LinearLayout lista;

    private final int FONDO = Color.rgb(17, 24, 39);
    private final int AMARILLO = Color.rgb(250, 204, 21);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        repositorio = new ProductoRepository(this);
        construirPantalla();
        cargarProductos();
    }

    private void construirPantalla() {
        LinearLayout pantalla = new LinearLayout(this);
        pantalla.setOrientation(LinearLayout.VERTICAL);
        pantalla.setPadding(24, 24, 24, 24);
        pantalla.setBackgroundColor(FONDO);

        TextView titulo = new TextView(this);
        titulo.setText("TAYRA | INVENTARIO");
        titulo.setTextColor(AMARILLO);
        titulo.setTextSize(25);
        titulo.setGravity(Gravity.CENTER);
        pantalla.addView(titulo);

        codigo = crearCampo("Código del producto");
        nombre = crearCampo("Nombre del producto");
        categoria = crearCampo("Categoría");
        precio = crearCampo("Precio");
        cantidad = crearCampo("Cantidad inicial");

        pantalla.addView(codigo);
        pantalla.addView(nombre);
        pantalla.addView(categoria);
        pantalla.addView(precio);
        pantalla.addView(cantidad);

        Button registrar = new Button(this);
        registrar.setText("REGISTRAR PRODUCTO");
        registrar.setOnClickListener(v -> registrarProducto());
        pantalla.addView(registrar);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("PRODUCTOS REGISTRADOS");
        subtitulo.setTextColor(AMARILLO);
        subtitulo.setTextSize(18);
        subtitulo.setPadding(0, 24, 0, 12);
        pantalla.addView(subtitulo);

        ScrollView scroll = new ScrollView(this);
        lista = new LinearLayout(this);
        lista.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(lista);
        pantalla.addView(scroll);

        setContentView(pantalla);
    }

    private EditText crearCampo(String pista) {
        EditText campo = new EditText(this);
        campo.setHint(pista);
        campo.setSingleLine(true);
        campo.setTextColor(Color.WHITE);
        campo.setHintTextColor(Color.LTGRAY);
        campo.setPadding(12, 8, 12, 8);
        return campo;
    }

    private void cargarProductos() {
        lista.removeAllViews();
        for (Producto producto : repositorio.obtenerTodos()) {
            agregarProductoALista(producto);
        }
    }

    private void registrarProducto() {
        try {
            String cod = codigo.getText().toString().trim();
            String nom = nombre.getText().toString().trim();
            String cat = categoria.getText().toString().trim();
            String textoPrecio = precio.getText().toString().trim();
            String textoCantidad = cantidad.getText().toString().trim();

            if (cod.isEmpty() || nom.isEmpty() || cat.isEmpty()
                    || textoPrecio.isEmpty() || textoCantidad.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double valor = Double.parseDouble(textoPrecio);
            int unidades = Integer.parseInt(textoCantidad);

            if (!Double.isFinite(valor) || valor < 0 || unidades < 0) {
                Toast.makeText(this, "Revisa los valores ingresados",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Producto producto = new Producto(cod, nom, cat, valor, unidades);

            if (repositorio.agregar(producto)) {
                agregarProductoALista(producto);
                limpiarCampos();
                Toast.makeText(this, "Producto guardado correctamente",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Ese código ya está registrado",
                        Toast.LENGTH_SHORT).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Revisa el precio y la cantidad",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void agregarProductoALista(Producto producto) {
        TextView elemento = new TextView(this);
        elemento.setText(
                producto.getNombre()
                + "\nCódigo: " + producto.getCodigo()
                + "\nCategoría: " + producto.getCategoria()
                + "\nPrecio: $" + producto.getPrecio()
                + "\nExistencias: " + producto.getCantidad()
        );
        elemento.setTextColor(Color.WHITE);
        elemento.setTextSize(15);
        elemento.setPadding(12, 16, 12, 16);
        lista.addView(elemento);
    }

    private void limpiarCampos() {
        codigo.setText("");
        nombre.setText("");
        categoria.setText("");
        precio.setText("");
        cantidad.setText("");
    }

    @Override
    protected void onDestroy() {
        if (repositorio != null) {
            repositorio.close();
        }
        super.onDestroy();
    }
}