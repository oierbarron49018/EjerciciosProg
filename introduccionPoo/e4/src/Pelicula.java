import java.util.ArrayList;

public class Pelicula {
    private String titulo;
    private int year;
    private double duracion;
    private String tipo;
    private ArrayList<Estudios> estudios;

    public Pelicula(String titulo, int year, int duracionMinutos, String tipo, ArrayList<Estudios> estudios) {
        this.titulo = titulo;
        this.year = year;
        this.duracion = duracionMinutos;
        this.tipo = tipo;
        this.estudios = new ArrayList<>(estudios);
    }

    public String getTitulo() { return titulo; }
    public int getYear() { return year; }
    public double getDuracion() { return duracion; }
    public String getTipo() { return tipo; }
    public ArrayList<Estudios> getEstudios() { return estudios; }

    @Override
    public String toString() {
        return titulo + " " + year + " - " + duracion + " min";
    }
}