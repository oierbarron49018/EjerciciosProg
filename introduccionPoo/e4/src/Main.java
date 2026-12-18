import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Crear los estudios usando ArrayList para los teléfonos
        Estudios e1 = new Estudios("Warner Bros", "Burbank", "4000 Warner Blvd",
                "www.warnerbros.com", LocalDate.of(1923, 4, 4), "EE.UU.",
                new ArrayList<>(Arrays.asList("555-0101", "555-0102")));

        Estudios e2 = new Estudios("Universal Pictures", "Universal City", "100 Universal City Plaza",
                "www.universalpictures.com", LocalDate.of(1912, 4, 30), "EE.UU.",
                new ArrayList<>(Arrays.asList("555-0201")));

        Estudios e3 = new Estudios("Syncopy", "Londres", "Pinewood Studios",
                "www.syncopy.com", LocalDate.of(2001, 1, 1), "Reino Unido",
                new ArrayList<>(Arrays.asList("555-0301")));

        Estudios e4 = new Estudios("A24", "Nueva York", "31 West 27th Street",
                "www.a24films.com", LocalDate.of(2012, 8, 20), "EE.UU.",
                new ArrayList<>(Arrays.asList("555-0401")));

        // 2. Crear las películas usando ArrayList
        ArrayList<Pelicula> peliculas = new ArrayList<>();
        peliculas.add(new Pelicula("Origen", 2010, 148, "Ciencia Ficción", new ArrayList<>(Arrays.asList(e1, e3))));
        peliculas.add(new Pelicula("Oppenheimer", 2023, 180, "Drama Histórico", new ArrayList<>(Arrays.asList(e2, e3))));
        peliculas.add(new Pelicula("El Caballero Oscuro", 2008, 152, "Acción", new ArrayList<>(Arrays.asList(e1, e3))));
        peliculas.add(new Pelicula("Todo a la vez en todas partes", 2022, 139, "Comedia/Ciencia Ficción", new ArrayList<>(Arrays.asList(e4))));
        peliculas.add(new Pelicula("Barbie", 2023, 114, "Comedia", new ArrayList<>(Arrays.asList(e1))));

        // --- REQUISITO 1: Estudio(s) de la película más larga ---
        Pelicula peliculaMasLarga = peliculas.get(0);
        for (Pelicula p : peliculas) {
            if (p.getDuracion() > peliculaMasLarga.getDuracion()) {
                peliculaMasLarga = p;
            }
        }

        System.out.println("=== PELÍCULA MÁS LARGA ===");
        System.out.println("Título: " + peliculaMasLarga.getTitulo() + " (" + peliculaMasLarga.getDuracion() + " min)");
        System.out.println("Estudios que la produjeron:");
        for (Estudios e : peliculaMasLarga.getEstudios()) {
            System.out.println(" - " + e.getNombre());
        }

        // --- REQUISITO 2: Estudio que más películas ha producido ---
        Map<Estudios, Integer> conteoEstudios = new HashMap<>();

        for (Pelicula p : peliculas) {
            for (Estudios e : p.getEstudios()) {
                // Si el estudio ya está en el mapa, sumamos 1; si no, empezamos en 1
                conteoEstudios.put(e, conteoEstudios.getOrDefault(e, 0) + 1);
            }
        }

        Estudios estudioTop = null;
        int maxPeliculas = 0;

        for (Map.Entry<Estudios, Integer> entry : conteoEstudios.entrySet()) {
            if (entry.getValue() > maxPeliculas) {
                maxPeliculas = entry.getValue();
                estudioTop = entry.getKey();
            }
        }

        System.out.println("\n=== ESTUDIO CON MÁS PRODUCCIONES ===");
        if (estudioTop != null) {
            System.out.println("Estudio: " + estudioTop.getNombre());
            System.out.println("Total de películas producidas: " + maxPeliculas);
        }
    }
}