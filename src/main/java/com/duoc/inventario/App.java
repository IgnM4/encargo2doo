package com.duoc.inventario;
/**
 *
 * @author ignac
 */
import com.duoc.inventario.core.Inventario;
import com.duoc.inventario.service.InventarioService;
import com.duoc.inventario.ui.MenuPrincipal;

/** Punto de entrada. Ejecuta: mvn -q exec:java */
public class App {
    public static void main(String[] args) {
        var service = new InventarioService(new Inventario());
        new MenuPrincipal(service).iniciar();
    }
}
