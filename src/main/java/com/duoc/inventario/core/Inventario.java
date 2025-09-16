package com.duoc.inventario.core;

import com.duoc.inventario.model.Producto;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

public class Inventario {
    private final Map<String, Producto> productos = new HashMap<>();

    public void agregar(Producto p) {
        Objects.requireNonNull(p, "Producto requerido");
        if (productos.containsKey(p.getCodigo()))
            throw new IllegalArgumentException("Código ya existe: " + p.getCodigo());
        productos.put(p.getCodigo(), p);
    }

    public void actualizar(Producto p) {
        Objects.requireNonNull(p, "Producto requerido");
        if (!productos.containsKey(p.getCodigo()))
            throw new NoSuchElementException("No existe: " + p.getCodigo());
        productos.put(p.getCodigo(), p);
    }

    public boolean eliminarPorCodigo(String codigo) {
        return productos.remove(Objects.requireNonNull(codigo, "codigo")) != null;
    }

    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    /** SOLO nombre; case-insensitive PERO acento-sensitive (NO quitar acentos). */
    public List<Producto> buscarPorNombre(String texto) {
        String t = normaliza(texto); // <— NO deacento aquí
        return productos.values().stream()
            .filter(p -> normaliza(p.getNombre()).contains(t))
            .sorted(Comparator.comparing(
                p -> Optional.ofNullable(p.getNombre()).orElse(""),
                String.CASE_INSENSITIVE_ORDER
            ))
            .collect(Collectors.toList());
    }

    /** Nombre O descripción; case-insensitive Y acento-insensitive (SÍ quitar acentos). */
    public List<Producto> buscarPorTexto(String texto) {
        String t = normalizaSinAcentos(texto); // <— deacento aquí
        return productos.values().stream()
            .filter(p -> {
                String nom  = normalizaSinAcentos(p.getNombre());
                String desc = normalizaSinAcentos(p.getDescripcion());
                return nom.contains(t) || desc.contains(t);
            })
            .sorted(Comparator.comparing(
                p -> Optional.ofNullable(p.getNombre()).orElse(""),
                String.CASE_INSENSITIVE_ORDER
            ))
            .collect(Collectors.toList());
    }

    public List<Producto> listarTodos() {
        return productos.values().stream()
            .sorted(Comparator.comparing(Producto::getCodigo, Comparator.nullsLast(String::compareTo)))
            .collect(Collectors.toUnmodifiableList());
    }

    public int size() { return productos.size(); }

    // ===== Normalizaciones =====

    /** Minúsculas + trim; conserva acentos (acento-sensitive). */
    private static String normaliza(String s) {
        return (s == null) ? "" : s.toLowerCase(Locale.ROOT).trim();
    }

    /** Minúsculas + sin diacríticos + trim (acento-insensitive). */
    private static String normalizaSinAcentos(String s) {
        if (s == null) return "";
        String base = Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return base.toLowerCase(Locale.ROOT).trim();
    }
}
