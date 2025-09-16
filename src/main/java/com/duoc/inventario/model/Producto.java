package com.duoc.inventario.model;
/**
 *
 * @author ignac
 */
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entidad inmutable en sus claves. Precio y stock se pueden actualizar
 * mediante métodos dedicados para mantener invariantes del dominio.
 */
public class Producto {
    private final String codigo;    // clave única
    private String nombre;
    private String descripcion;
    private BigDecimal precio;      // evita errores de double en dinero
    private int stock;

    // Constructor privado: obliga a usar el Builder.
    private Producto(String codigo, String nombre, String descripcion,
                     BigDecimal precio, int stock) {
        this.codigo = Objects.requireNonNull(codigo, "codigo requerido").trim();
        setNombre(nombre);
        setDescripcion(descripcion);
        setPrecio(precio);
        setStock(stock);
    }

    // ===== Reglas de negocio =====
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        this.nombre = nombre.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = (descripcion == null) ? "" : descripcion.trim();
    }

    public void setPrecio(BigDecimal precio) {
        if (precio == null || precio.signum() < 0) throw new IllegalArgumentException("Precio inválido");
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock negativo");
        this.stock = stock;
    }

    // ===== Operaciones del dominio =====
    /** Actualiza precio de forma atómica validando no-negatividad. */
    public void actualizarPrecio(BigDecimal nuevoPrecio) { setPrecio(nuevoPrecio); }

    /** Incrementa stock (para reposición). */
    public void incrementarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0");
        setStock(this.stock + cantidad);
    }

    /** Decrementa stock (para ventas/ajustes). */
    public void decrementarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0");
        if (cantidad > this.stock) throw new IllegalStateException("Stock insuficiente");
        setStock(this.stock - cantidad);
    }

    // ===== Getters =====
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public int getStock() { return stock; }

    // ===== Builder: construcción segura y legible =====
    public static class Builder {
        private String codigo, nombre, descripcion = "";
        private BigDecimal precio = BigDecimal.ZERO;
        private int stock = 0;

        public Builder codigo(String v) { this.codigo = v; return this; }
        public Builder nombre(String v) { this.nombre = v; return this; }
        public Builder descripcion(String v) { this.descripcion = v; return this; }
        public Builder precio(BigDecimal v) { this.precio = v; return this; }
        public Builder stock(int v) { this.stock = v; return this; }

        public Producto build() { return new Producto(codigo, nombre, descripcion, precio, stock); }
    }
}
