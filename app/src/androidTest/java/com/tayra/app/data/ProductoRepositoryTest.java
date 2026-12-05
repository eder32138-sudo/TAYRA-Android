package com.tayra.app.data;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.tayra.app.model.Producto;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class ProductoRepositoryTest {

    private ProductoRepository repository;
    private Context context;

    @Before
    public void configurar() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.deleteDatabase("tayra.db");
        repository = new ProductoRepository(context);
    }

    @After
    public void limpiar() {
        repository.close();
        context.deleteDatabase("tayra.db");
    }

    @Test
    public void registrarYBuscarProducto() {
        Producto producto = new Producto(
                "TEST001", "Arroz", "Granos", 3000.0, 10
        );

        assertTrue(repository.agregar(producto));

        Producto encontrado = repository.buscarPorCodigo("TEST001");

        assertNotNull(encontrado);
        assertEquals("Arroz", encontrado.getNombre());
        assertEquals(10, encontrado.getCantidad());
    }

    @Test
    public void actualizarExistencias() {
        Producto producto = new Producto(
                "TEST002", "Leche", "Lácteos", 5000.0, 15
        );

        assertTrue(repository.agregar(producto));
        assertTrue(repository.actualizarExistencias("TEST002", 5));

        Producto actualizado = repository.buscarPorCodigo("TEST002");

        assertNotNull(actualizado);
        assertEquals(20, actualizado.getCantidad());
    }
}