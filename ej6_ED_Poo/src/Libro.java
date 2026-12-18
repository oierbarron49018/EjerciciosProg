public class Libro {
    private String isbn;
    private String titulo;
    private boolean prestado;

    public Libro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.prestado = false; // Por defecto, el libro está disponible
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void marcarComoPrestado() {
        this.prestado = true;
    }

    public void marcarComoDevuelto() {
        this.prestado = false;
    }

    public void mostrarInformacion() {
        String estado = prestado ? "Prestado" : "Disponible";
        System.out.println("Libro [ISBN: " + isbn + ", Título: " + titulo + ", Estado: " + estado + "]");
    }
}