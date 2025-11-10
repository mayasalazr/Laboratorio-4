package modelo;

public class Video extends Contenido {
    private String url;

    public Video(String titulo, String categoria, String autor, String fecha, String url) {
        super(titulo, categoria, autor, fecha);
        this.url = url;
    }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    @Override
    public void publicar() {
        System.out.println("Video publicado: " + titulo + " (URL: " + url + ")");
    }

    @Override
    public void mostrar() {
        System.out.println("---- Video ----");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Fecha: " + fecha);
        System.out.println("Categoría: " + categoria);
        System.out.println("URL: " + url);
        System.out.println("------------------");
    }
}
