package com.duoc.inventario.model;
/**
 *
 * @author ignac
 */
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void crearProductoOk() {
        var p = new Producto.Builder()
                .codigo("A1").nombre("Mouse").descripcion("Óptico")
                .precio(new BigDecimal("7990")).stock(10).build();
        assertEquals("A1", p.getCodigo());
        assertEquals("Mouse", p.getNombre());
        assertEquals(0, new BigDecimal("7990").compareTo(p.getPrecio()));
        assertEquals(10, p.getStock());
    }

    @Test
    void actualizarPrecioYStock() {
        var p = new Producto.Builder()
                .codigo("B1").nombre("Teclado")
                .precio(new BigDecimal("9990")).stock(5).build();
        p.actualizarPrecio(new BigDecimal("10990"));
        p.incrementarStock(3);
        p.decrementarStock(2);
        assertEquals(0, new BigDecimal("10990").compareTo(p.getPrecio()));
        assertEquals(6, p.getStock());
    }

    @Test
    void validaPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () ->
            new Producto.Builder().codigo("X").nombre("Err")
                .precio(new BigDecimal("-1")).stock(0).build());
    }
}
