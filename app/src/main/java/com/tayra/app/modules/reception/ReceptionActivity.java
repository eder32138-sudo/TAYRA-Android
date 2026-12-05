package com.tayra.app.modules.reception;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.tayra.app.data.ProductoRepository;
import com.tayra.app.model.Producto;

public class ReceptionActivity extends Activity {

    private ProductoRepository repositorio;
    private EditText codigo, cantidad;
    private TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        repositorio = new ProductoRepository(this);

        LinearLayout pantalla = new LinearLayout(this);
        pantalla.setOrientation(LinearLayout.VERTICAL);
        pantalla.setPadding(30, 30, 30, 30);
        pantalla.setBackgroundColor(Color.rgb(17, 24, 39));

        TextView titulo = new TextView(this);
        titulo.setText("TAYRA | RECEPCIÓN");
        titulo.setTextColor(Color.rgb(250, 204, 21));
        titulo.setTextSize(25);
        titulo.setGravity(Gravity.CENTER);
        pantalla.addView(titulo);

        codigo = crearCampo("Código del producto");
        cantidad = crearCampo("Cantidad recibida");

        pantalla.addView(codigo);
        pantalla.addView(cantidad);

        Button recibir = new Button(this);
        recibir.setText("REGISTRAR RECEPCIÓN");
        recibir.setOnClickListener(v -> registrarRecepcion());
        pantalla.addView(recibir);

        resultado = new TextView(this);
        resultado.setTextColor(Color.WHITE);
        resultado.setTextSize(16);
        resultado.setPadding(0, 25, 0, 0);
        pantalla.addView(resultado);

        setContentView(pantalla);
    }

    private EditText crearCampo(String pista) {
        EditText campo = new EditText(this);
        campo.setHint(pista);
        campo.setSingleLine(true);
        campo.setTextColor(Color.WHITE);
        campo.setHintTextColor(Color.LTGRAY);
        return campo;
    }

    private void registrarRecepcion() {
        String cod = codigo.getText().toString().trim();
        String textoCantidad = cantidad.getText().toString().trim();

        if (cod.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int unidades = Integer.parseInt(textoCantidad);

            if (unidades <= 0) {
                Toast.makeText(this, "La cantidad debe ser mayor que cero",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Producto producto = repositorio.buscarPorCodigo(cod);

            if (producto == null) {
                Toast.makeText(this, "Producto no encontrado",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (unidades > Integer.MAX_VALUE - producto.getCantidad()) {
                Toast.makeText(this, "Cantidad demasiado grande",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (repositorio.actualizarExistencias(cod, unidades)) {
                resultado.setText(
                        "Recepción registrada correctamente\n\nProducto: "
                        + producto.getNombre()
                        + "\nCantidad recibida: " + unidades
                        + "\nExistencias actuales: "
                        + (producto.getCantidad() + unidades)
                );

                codigo.setText("");
                cantidad.setText("");

                Toast.makeText(this, "Inventario actualizado",
                        Toast.LENGTH_SHORT).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingresa una cantidad válida",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        if (repositorio != null) {
            repositorio.close();
        }
        super.onDestroy();
    }
}