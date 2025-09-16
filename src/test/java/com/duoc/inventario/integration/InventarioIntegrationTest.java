package com.duoc.inventario.integration;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.core.Inventario;
import com.duoc.inventario.service.InventarioService;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Flujo end-to-end: crear -> actualizar -> buscar -> eliminar
 * y chequeo de consistencia del estado.
 */
class InventarioIntegrationTest {

    @Test
    void flujoCompleto() {
        var service = new InventarioService(new Inventario());

        // 1) Alta
        service.crearProducto("Z1","Notebook","14 pulgadas",new BigDecimal("399990"),5);
        assertEquals(1, service.listarTodos().size());

        // 2) Actualización
        service.actualizarPrecio("Z1", new BigDecimal("379990"));
        service.ajustarStock("Z1", +3);
        assertEquals(8, service.buscarPorCodigo("Z1").getStock());

        // 3) Consulta por texto
        assertFalse(service.buscarPorTexto("note").isEmpty());

        // 4) Baja
        assertTrue(service.eliminar("Z1"));
        assertTrue(service.listarTodos().isEmpty());
    }
}
