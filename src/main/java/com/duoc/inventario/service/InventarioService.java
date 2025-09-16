package com.duoc.inventario.service;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.core.Inventario;
import com.duoc.inventario.model.Producto;
import com.duoc.inventario.report.ReporteInventario;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

/** Fachada de aplicación para desacoplar UI de reglas/repositorio. */
public class InventarioService {
    private final Inventario repo;

    public InventarioService(Inventario repo) { this.repo = repo; }

    public void crearProducto(String codigo, String nombre, String descripcion, BigDecimal precio, int stock) {
        Producto p = new Producto.Builder()
                .codigo(codigo).nombre(nombre).descripcion(descripcion)
                .precio(precio).stock(stock).build();
        repo.agregar(p);
    }

    public boolean eliminar(String codigo) { return repo.eliminarPorCodigo(codigo); }

    public Producto buscarPorCodigo(String codigo) { return repo.buscarPorCodigo(codigo); }

    public List<Producto> buscarPorTexto(String texto) { return repo.buscarPorTexto(texto); }

    public List<Producto> listarTodos() { return repo.listarTodos(); }

    public void actualizarPrecio(String codigo, BigDecimal nuevoPrecio) {
        Producto p = exige(codigo);
        p.actualizarPrecio(nuevoPrecio);
        repo.actualizar(p);
    }

    public void ajustarStock(String codigo, int delta) {
        Producto p = exige(codigo);
        if (delta > 0) p.incrementarStock(delta); else p.decrementarStock(Math.abs(delta));
        repo.actualizar(p);
    }

    public String generarResumen() {
        return ReporteInventario.generarResumen(repo.listarTodos());
    }

    public void exportarCSV(Path destino) throws IOException {
        ReporteInventario.exportarCSV(repo.listarTodos(), destino);
    }

    private Producto exige(String codigo) {
        Producto p = repo.buscarPorCodigo(codigo);
        if (p == null) throw new IllegalArgumentException("No existe producto: " + codigo);
        return p;
    }
}
