package modelo;

public abstract class Contenido implements Publicable {
    protected String titulo;
    protected String categoria;
    protected String autor;
    protected String fecha;

    public Contenido(String titulo, String categoria, String autor, String fecha) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.autor = autor;
        this.fecha = fecha;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    @Override
    public String toString() {
        return String.format("%s [titulo=%s, categoria=%s, autor=%s, fecha=%s]",
                this.getClass().getSimpleName(), titulo, categoria, autor, fecha);
    }
}
