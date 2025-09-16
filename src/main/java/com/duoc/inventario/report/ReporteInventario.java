package com.duoc.inventario.report;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.model.Producto;
import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

/** Generación de informes (texto legible y CSV para otros sistemas). */
public class ReporteInventario {

    /** Resumen legible para consola. */
    public static String generarResumen(List<Producto> productos) {
        StringBuilder sb = new StringBuilder();
        sb.append("== RESUMEN INVENTARIO ==\n");
        BigDecimal total = BigDecimal.ZERO;
        for (Producto p : productos) {
            BigDecimal valor = p.getPrecio().multiply(BigDecimal.valueOf(p.getStock()));
            total = total.add(valor);
            sb.append(String.format("- %s | %s | $%s | stock=%d | valor=$%s%n",
                    p.getCodigo(), p.getNombre(), p.getPrecio(), p.getStock(), valor));
        }
        sb.append("Valor total inventario: $").append(total).append('\n');
        return sb.toString();
    }

    /** Exporta CSV con separador ';' y cabecera. */
    public static void exportarCSV(List<Producto> productos, Path destino) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(destino.toFile()), StandardCharsets.UTF_8))) {
            bw.write("codigo;nombre;descripcion;precio;stock\n");
            for (Producto p : productos) {
                bw.write(escape(p.getCodigo()) + ";" + escape(p.getNombre()) + ";" +
                         escape(p.getDescripcion()) + ";" + p.getPrecio() + ";" + p.getStock() + "\n");
            }
        }
    }

    private static String escape(String s) { return s == null ? "" : s.replace(";", ","); }
}
