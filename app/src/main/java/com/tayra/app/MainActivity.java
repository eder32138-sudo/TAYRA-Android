package com.tayra.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.content.Intent;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

import com.tayra.app.modules.inventory.InventoryActivity;
import com.tayra.app.modules.reception.ReceptionActivity;

public class MainActivity extends Activity {

    private final int FONDO = Color.rgb(17, 24, 39);
    private final int AMARILLO = Color.rgb(250, 204, 21);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout pantalla = new LinearLayout(this);
        pantalla.setOrientation(LinearLayout.VERTICAL);
        pantalla.setGravity(Gravity.CENTER);
        pantalla.setPadding(30, 30, 30, 30);
        pantalla.setBackgroundColor(FONDO);

        TextView titulo = new TextView(this);
        titulo.setText("TAYRA");
        titulo.setTextSize(36);
        titulo.setTextColor(AMARILLO);
        titulo.setGravity(Gravity.CENTER);

        TextView mensaje = new TextView(this);
        mensaje.setText("Sistema de inventario y ventas\n\nGestiona tus productos fácilmente");
        mensaje.setTextSize(18);
        mensaje.setTextColor(Color.WHITE);
        mensaje.setGravity(Gravity.CENTER);
        mensaje.setPadding(24, 30, 24, 30);

        Button botonInventario = crearBoton("INVENTARIO");
        botonInventario.setOnClickListener(v ->
                startActivity(new Intent(this, InventoryActivity.class)));

        Button botonRecepcion = crearBoton("RECEPCIÓN DE MERCANCÍA");
        botonRecepcion.setOnClickListener(v ->
                startActivity(new Intent(this, ReceptionActivity.class)));

        pantalla.addView(titulo);
        pantalla.addView(mensaje);
        pantalla.addView(botonInventario);
        pantalla.addView(botonRecepcion);

        setContentView(pantalla);
    }

    private Button crearBoton(String texto) {
        Button boton = new Button(this);
        boton.setText(texto);
        boton.setTextColor(FONDO);
        boton.setTextSize(15);
        boton.setBackgroundColor(AMARILLO);

        LinearLayout.LayoutParams parametros =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        parametros.setMargins(0, 12, 0, 12);
        boton.setLayoutParams(parametros);

        return boton;
    }
}