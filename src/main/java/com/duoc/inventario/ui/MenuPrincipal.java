package com.duoc.inventario.ui;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.core.Inventario;
import com.duoc.inventario.service.InventarioService;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.Scanner;

/** Menú simple por consola para operar el inventario. */
public class MenuPrincipal {
    private final InventarioService service;
    private final Scanner sc = new Scanner(System.in);

    public MenuPrincipal(InventarioService service) { this.service = service; }

    public void iniciar() {
        int op;
        do {
            mostrarMenu();
            op = leerInt("Opción: ");
            try {
                switch (op) {
                    case 1 -> crear();
                    case 2 -> actualizarPrecio();
                    case 3 -> ajustarStock();
                    case 4 -> eliminar();
                    case 5 -> buscarTexto();
                    case 6 -> listar();
                    case 7 -> exportarCSV();
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (op != 0);
    }

    private void mostrarMenu() {
        System.out.println("""
                \n== GESTIÓN INVENTARIO ==
                1) Crear producto
                2) Actualizar precio
                3) Ajustar stock (+/-)
                4) Eliminar producto
                5) Buscar (nombre/descripcion)
                6) Listar y resumen
                7) Exportar CSV
                0) Salir""");
    }

    private void crear() {
        String codigo = leer("Código: ");
        String nombre = leer("Nombre: ");
        String desc   = leer("Descripción: ");
        BigDecimal precio = new BigDecimal(leer("Precio: ").replace(",", "."));
        int stock = leerInt("Stock: ");
        service.crearProducto(codigo, nombre, desc, precio, stock);
        System.out.println("OK: creado.");
    }

    private void actualizarPrecio() {
        String codigo = leer("Código: ");
        BigDecimal precio = new BigDecimal(leer("Nuevo precio: ").replace(",", "."));
        service.actualizarPrecio(codigo, precio);
        System.out.println("OK: precio actualizado.");
    }

    private void ajustarStock() {
        String codigo = leer("Código: ");
        int delta = leerInt("Cantidad (+ repone / - descuenta): ");
        service.ajustarStock(codigo, delta);
        System.out.println("OK: stock ajustado.");
    }

    private void eliminar() {
        String codigo = leer("Código a eliminar: ");
        boolean ok = service.eliminar(codigo);
        System.out.println(ok ? "Eliminado" : "No existía");
    }

    private void buscarTexto() {
        String q = leer("Buscar: ");
        service.buscarPorTexto(q).forEach(p ->
            System.out.printf("- %s | %s | $%s | stock=%d%n",
                p.getCodigo(), p.getNombre(), p.getPrecio(), p.getStock())
        );
    }

    private void listar() {
        System.out.println(service.generarResumen());
    }

    private void exportarCSV() {
        String ruta = leer("Ruta destino CSV (p.ej. inventario.csv): ");
        try {
            service.exportarCSV(Path.of(ruta));
            System.out.println("OK: exportado a " + ruta);
        } catch (Exception e) { System.out.println("ERROR exportando: " + e.getMessage()); }
    }

    // ===== utilidades de lectura =====
    private String leer(String msg) { System.out.print(msg); return sc.nextLine(); }
    private int leerInt(String msg)  { return Integer.parseInt(leer(msg)); }
}
