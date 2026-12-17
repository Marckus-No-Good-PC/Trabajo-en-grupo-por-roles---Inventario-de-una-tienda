package org.inventarioTienda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

public class ProductoTest {
    @Test
    void constructorDatosCorrectos() {
        Producto producto = new Producto("P1", "Teclado", 20.0, 10);

        assertEquals("P1", producto.getCodigo());
        assertEquals("Teclado", producto.getNombre());
        assertEquals(20.0, producto.getPrecio());
        assertEquals(10, producto.getStock());
    }

    @Test
    void constructorPrecioNegativo() {
        Producto producto = new Producto("P2", "Monitor", -20, 10);

        assertEquals(0.0, producto.getPrecio());
    }

    @Test
    void constructorStockNegativo() {
        Producto producto = new Producto("P3", "Raton", 20.0, -10);

        assertEquals(0, producto.getStock());
    }

    @Test
    void constructorNombreVacio() {
        Producto producto = new Producto("P4", "", 20.0, 10);

        assertEquals("Sin nombre", producto.getNombre());
    }

    @Test
    void venderNormal() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto.vender(5));
        assertEquals(5, producto.getStock());
    }

    @Test
    void venderTodoStock() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto.vender(10));
        assertEquals(0, producto.getStock());
    }

    @Test
    void venderMas() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertFalse(producto.vender(11));
        assertEquals(10, producto.getStock());
    }

    @Test
    void venderCantidad0() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertFalse(producto.vender(0));
        assertEquals(10, producto.getStock());
    }

    @Test
    void venderCantNegativa() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertFalse(producto.vender(-10));
        assertEquals(10, producto.getStock());
    }

    @Test
    void reponer() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto.reponer(3));
        assertEquals(13, producto.getStock());
        assertFalse(producto.reponer(0));
        assertEquals(13, producto.getStock());
        assertFalse(producto.reponer(-1));
        assertEquals(13, producto.getStock());
    }

    @Test
    void setPrecio() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto.setPrecio(10.0));
        assertEquals(10.0, producto.getPrecio());
        assertTrue(producto.setPrecio(0));
        assertEquals(0.0, producto.getPrecio());
        assertFalse(producto.setPrecio(-10.0));
        assertEquals(0.0, producto.getPrecio());
    }

    @Test
    void aplicarDescuento() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto.aplicarDescuento(25));
        assertEquals(15.0, producto.getPrecio());

        Producto producto2 = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto2.aplicarDescuento(0));
        assertEquals(20, producto2.getPrecio());

        Producto producto3 = new Producto("P5", "Teclado", 20.0, 10);

        assertTrue(producto3.aplicarDescuento(100));
        assertEquals(0.0, producto3.getPrecio());
    }

    @Test
    void hayStock() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 0);

        assertFalse(producto.hayStock());
    }

    @Test
    void hayStock1() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 1);

        assertTrue(producto.hayStock());
    }

    @Test
    void calcularValorStock() {
        Producto producto = new Producto("P5", "Teclado", 20.0, 10);

        assertEquals(200, producto.calcularValorStock());
        assertEquals(20.0, producto.getPrecio());
    }

}
