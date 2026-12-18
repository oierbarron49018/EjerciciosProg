import java.time.LocalDate;

public class Prestamo {
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now(); // Toma la fecha actual
        this.libro.marcarComoPrestado();      // Cambia el estado del libro
    }

    public void devolverLibro() {
        this.libro.marcarComoDevuelto();
        System.out.println("El libro '" + libro.getTitulo() + "' ha sido devuelto por " + usuario.getNombre() + ".");
    }

    public void mostrarPrestamo() {
        System.out.println("--- DETALLE DEL PRÉSTAMO ---");
        usuario.mostrarDatos();
        libro.mostrarInformacion();
        System.out.println("Fecha del préstamo: " + fechaPrestamo);
        System.out.println("----------------------------");
    }
}