package com.duoc.inventario.core;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.model.Producto;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    private Producto p(String cod) {
        return new Producto.Builder().codigo(cod).nombre("N"+cod)
                .precio(new BigDecimal("1000")).stock(1).build();
    }

    @Test
    void agregarYContener() {
        var inv = new Inventario();
        inv.agregar(p("A"));
        assertNotNull(inv.buscarPorCodigo("A"));
        assertEquals(1, inv.size());
    }

    @Test
    void noPermiteDuplicado() {
        var inv = new Inventario();
        inv.agregar(p("A"));
        assertThrows(IllegalArgumentException.class, () -> inv.agregar(p("A")));
    }

    @Test
    void eliminarInexistenteDaFalse() {
        var inv = new Inventario();
        assertFalse(inv.eliminarPorCodigo("X"));
    }

    @Test
    void buscarPorNombreYTexto() {
        var inv = new Inventario();
        inv.agregar(new Producto.Builder().codigo("1").nombre("Café molido")
                .descripcion("Bebida").precio(new BigDecimal("1")).stock(1).build());
        inv.agregar(new Producto.Builder().codigo("2").nombre("Cafetera")
                .descripcion("Electrohogar").precio(new BigDecimal("1")).stock(1).build());
        assertEquals(2, inv.buscarPorTexto("cafe").size()); // nombre+descr.
        assertEquals(1, inv.buscarPorNombre("cafe").size()); // sólo nombre
    }
}
