package vista;

import controlador.ControladorContenido;
import modelo.*;

import java.util.List;
import java.util.Scanner;

public class VistaCMS {
    private final ControladorContenido controlador;
    private final Scanner scanner;
    private Usuario usuarioActual;

    public VistaCMS(ControladorContenido controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("=== Bienvenido al CMS ===");
        login();
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione opción: ");
            switch (opcion) {
                case 1 -> crearContenido();
                case 2 -> eliminarContenido();
                case 3 -> listarContenidos();
                case 4 -> buscarPorCategoria();
                case 5 -> generarReporte();
                case 0 -> salir = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void login() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Rol (ADMIN/EDITOR): ");
        String rol = scanner.nextLine().trim().toUpperCase();
        if ("ADMIN".equals(rol)) usuarioActual = new Administrador(nombre);
        else usuarioActual = new Editor(nombre);
    }

    private void mostrarMenu() {
        System.out.println("\n--- Menú ---");
        System.out.println("1. Crear contenido");
        System.out.println("2. Eliminar contenido (ADMIN)");
        System.out.println("3. Listar contenidos");
        System.out.println("4. Buscar por categoría");
        System.out.println("5. Generar reporte");
        System.out.println("0. Salir");
    }

    private void crearContenido() {
        System.out.println("Tipo: 1=Artículo 2=Video 3=Imagen");
        int tipo = leerEntero("Opción: ");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Fecha: ");
        String fecha = scanner.nextLine();

        switch (tipo) {
            case 1 -> controlador.crearContenido(new Articulo(titulo, categoria, autor, fecha, "Texto..."));
            case 2 -> controlador.crearContenido(new Video(titulo, categoria, autor, fecha, "url.com"));
            case 3 -> controlador.crearContenido(new Imagen(titulo, categoria, autor, fecha, "ruta.jpg"));
            default -> System.out.println("Tipo inválido.");
        }
    }

    private void eliminarContenido() {
        System.out.print("Título del contenido: ");
        String titulo = scanner.nextLine();
        boolean ok = controlador.eliminarContenido(titulo, usuarioActual);
        System.out.println(ok ? "Eliminado." : "No se eliminó.");
    }

    private void listarContenidos() {
        List<Contenido> lista = controlador.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay contenidos.");
        else lista.forEach(System.out::println);
    }

    private void buscarPorCategoria() {
        System.out.print("Categoría: ");
        String cat = scanner.nextLine();
        List<Contenido> res = controlador.buscarPorCategoria(cat);
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }

    private void generarReporte() {
        System.out.println(controlador.generarReporteResumen());
    }

    private int leerEntero(String msg) {
        System.out.print(msg);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }
}
