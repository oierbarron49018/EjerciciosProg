import java.util.ArrayList;
import java.util.List;

public class BibliotecaApp {

    public static void main(String[] args) {
        // 1. Crear usuarios y libros de forma independiente
        Usuario u1 = new Usuario("U001", "Ana Gómez");
        Usuario u2 = new Usuario("U002", "Carlos Ruiz");

        Libro l1 = new Libro("978-84-376-0494-7", "Cien años de soledad");
        Libro l2 = new Libro("978-84-204-7183-9", "El Quijote");

        List<Prestamo> listaPrestamos = new ArrayList<>();

        // 2. Registrar préstamos válidos
        Prestamo p1 = registrarPrestamo(u1, l1);
        if (p1 != null) listaPrestamos.add(p1);

        Prestamo p2 = registrarPrestamo(u1, l2); // Ana pide otro libro
        if (p2 != null) listaPrestamos.add(p2);

        // 3. Intentar prestar un libro que YA está prestado (l1)
        System.out.println("\nIntentando prestar 'Cien años de soledad' a Carlos...");
        Prestamo p3 = registrarPrestamo(u2, l1);
        if (p3 != null) listaPrestamos.add(p3);

        // 4. Mostrar los préstamos registrados
        System.out.println("\n=== PRÉSTAMOS REGISTRADOS ===");
        for (Prestamo p : listaPrestamos) {
            p.mostrarPrestamo();
        }

        // 5. Devolver el libro l1 y volver a prestarlo a Carlos
        System.out.println("\n=== DEVOLUCIÓN Y NUEVO PRÉSTAMO ===");
        p1.devolverLibro();
        Prestamo p4 = registrarPrestamo(u2, l1);
        if (p4 != null) {
            listaPrestamos.add(p4);
            p4.mostrarPrestamo();
        }
    }

    // Método para validar y evitar prestar un libro ya prestado
    public static Prestamo registrarPrestamo(Usuario usuario, Libro libro) {
        if (libro.isPrestado()) {
            System.out.println("ERROR: El libro '" + libro.getTitulo() + "' ya está prestado. No se puede realizar el préstamo a " + usuario.getNombre() + ".");
            return null;
        }
        System.out.println("ÉXITO: Préstamo registrado para " + usuario.getNombre() + " -> " + libro.getTitulo());
        return new Prestamo(usuario, libro);
    }
}