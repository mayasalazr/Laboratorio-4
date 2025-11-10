package modelo;

public class Articulo extends Contenido {
    private String texto;

    public Articulo(String titulo, String categoria, String autor, String fecha, String texto) {
        super(titulo, categoria, autor, fecha);
        this.texto = texto;
    }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    @Override
    public void publicar() {
        System.out.println("Artículo publicado: " + titulo);
    }

    @Override
    public void mostrar() {
        System.out.println("---- Artículo ----");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Fecha: " + fecha);
        System.out.println("Categoría: " + categoria);
        System.out.println("Texto: " + texto);
        System.out.println("------------------");
    }
}
