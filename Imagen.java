package modelo;

public class Imagen extends Contenido {
    private String rutaArchivo;

    public Imagen(String titulo, String categoria, String autor, String fecha, String rutaArchivo) {
        super(titulo, categoria, autor, fecha);
        this.rutaArchivo = rutaArchivo;
    }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    @Override
    public void publicar() {
        System.out.println("Imagen publicada: " + titulo + " (Archivo: " + rutaArchivo + ")");
    }

    @Override
    public void mostrar() {
        System.out.println("---- Imagen ----");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Fecha: " + fecha);
        System.out.println("Categoría: " + categoria);
        System.out.println("Ruta: " + rutaArchivo);
        System.out.println("------------------");
    }
}
