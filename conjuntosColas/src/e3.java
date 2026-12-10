import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class e3 {
    public static Scanner sc=new Scanner(System.in);
    public static Deque<String> listaLibros=new ArrayDeque<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu(){
        boolean salir=false;
        do {
            System.out.println("---------");
            System.out.println("MENU");
            System.out.println("---------");
            System.out.println("A - Añadir un libro a la pila");
            System.out.println("B - Consultar libro superior");
            System.out.println("C - Retirar libro superior");
            System.out.println("D - Mostrar todos los libros");
            System.out.println("E - Verificar si la pila esta vacia");
            System.out.println("F - Salir");
            System.out.println("---------");
            char input = sc.nextLine().toUpperCase().trim().charAt(0);
            switch (input) {
                case 'A' -> {
                    añadirLibro();
                }
                case 'B' -> {
                    consultarLibroSup();
                }
                case 'C' -> {
                    retirarLibroSup();
                }
                case 'D' -> {
                    mostrarLibros();
                }
                case 'E' -> {
                    verificarPila();
                }
                case 'F' -> {
                    salir=true;
                }
            }
        }while (salir!=true);
    }
    public static void añadirLibro(){
        System.out.println("Escribe el libro que quieres añadir");
        String titulo=sc.nextLine();
        listaLibros.addFirst(titulo);
        System.out.println("El libro "+titulo+" se ha añadidio correctamente");
    }

    public static void consultarLibroSup(){
        System.out.println("El libro en la cima de la pila es "+listaLibros.peek());
    }

    public static void retirarLibroSup(){
        String borrado=listaLibros.peek();
        listaLibros.removeFirst();
        System.out.println("Se ha eliminado correctamente"+borrado);
    }

    public static void mostrarLibros(){
        for (String libro : listaLibros) {
            System.out.println(libro);
        }
    }

    public static void verificarPila(){
        if (listaLibros.isEmpty()) {
            System.out.println("No hay libros en este momento");
        }else{
            System.out.println("Ahora mismo hay "+listaLibros.size()+" libros");
        }
    }

}
