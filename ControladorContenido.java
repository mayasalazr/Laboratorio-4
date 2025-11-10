package controlador;

import modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ControladorContenido {
    private final List<Contenido> contenidos;

    public ControladorContenido() {
        contenidos = new ArrayList<>();
    }

    public void crearContenido(Contenido c) {
        contenidos.add(c);
        System.out.println("Contenido agregado: " + c.getTitulo());
    }

    public boolean eliminarContenido(String titulo, Usuario u) {
        if (u == null || !"ADMIN".equals(u.getRol())) {
            System.out.println("Permisos insuficientes para eliminar. Requiere ADMIN.");
            return false;
        }
        return contenidos.removeIf(c -> c.getTitulo().equalsIgnoreCase(titulo));
    }

    public List<Contenido> buscarPorCategoria(String categoria) {
        return contenidos.stream()
                .filter(c -> c.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public List<Contenido> listarTodos() {
        return new ArrayList<>(contenidos);
    }

    public Contenido buscarPorTitulo(String titulo) {
        return contenidos.stream()
                .filter(c -> c.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public String generarReporteResumen() {
        long articulos = contenidos.stream().filter(c -> c instanceof Articulo).count();
        long videos = contenidos.stream().filter(c -> c instanceof Video).count();
        long imagenes = contenidos.stream().filter(c -> c instanceof Imagen).count();
        return String.format("Resumen: Artículos=%d, Videos=%d, Imágenes=%d", articulos, videos, imagenes);
    }
}
