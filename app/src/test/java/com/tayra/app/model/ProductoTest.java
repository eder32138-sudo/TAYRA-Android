package com.tayra.app.model;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    @Test
    public void verificarDatosDelProducto() {
        Producto producto = new Producto(
                "TAY002",
                "Leche",
                "Lácteos",
                5000.0,
                15
        );

        assertEquals("TAY002", producto.getCodigo());
        assertEquals("Leche", producto.getNombre());
        assertEquals("Lácteos", producto.getCategoria());
        assertEquals(5000.0, producto.getPrecio(), 0.001);
        assertEquals(15, producto.getCantidad());
    }

    @Test
    public void verificarActualizacionDeCantidad() {
        Producto producto = new Producto(
                "TAY002",
                "Leche",
                "Lácteos",
                5000.0,
                15
        );

        producto.setCantidad(20);

        assertEquals(20, producto.getCantidad());
    }
}