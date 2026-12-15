import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class e4 {
    public static Scanner sc=new Scanner(System.in);
    public static Map<Integer, String> telefonosNombres=new HashMap<>();

    public static void main(String[] args) {
        boolean continuar=false;
        int numero;
        String nombre;
        do{
            System.out.println("Introduce el numero de telefono:");
            numero=sc.nextInt();
            System.out.println("Introduce el Nombre:");
            nombre=sc.nextLine();
            telefonosNombres.put(numero,nombre);
            System.out.println("Quieres añadir otro numero? (S/N)");
            char input=sc.nextLine().trim().toUpperCase().charAt(0);
            if (input == 'N') {
                continuar=false;
            }
        }while(continuar!=true);
        menu();
    }

    public static void menu(){
        boolean salir=false;
        do {
            System.out.println("---------");
            System.out.println("MENU");
            System.out.println("---------");
            System.out.println("1 - Añadir nuevo numero");
            System.out.println("2 - Borrar un numero");
            System.out.println("3 - Buscar por numero");
            System.out.println("4 - Borrar por nombre");
            System.out.println("5 - Buscar por nombre");
            System.out.println("6 - Salir");
            System.out.println("---------");
            char input = sc.nextLine().toUpperCase().trim().charAt(0);
            switch (input) {
                case 1 -> {
                    añadirNumero();
                }
                case 2 -> {
                    borrarNumero();
                }
                case 3 -> {
                    buscarNumero();
                }
                case 4 -> {
                    borrarNombre();
                }
                case 5 -> {
                    buscarNombre();
                }
                case 6 -> {
                    salir=true;
                }
            }
        }while (salir!=true);
    }
    public static void añadirNumero(){
        int numero;
        String nombre;
        System.out.println("Introduce el numero de telefono:");
        numero=sc.nextInt();
        System.out.println("Introduce el Nombre:");
        nombre=sc.nextLine();
        telefonosNombres.put(numero,nombre);
        System.out.println("El numero "+numero+" asociado al nombre "+nombre+" se ha añadido correctamente");
    }
    public static void borrarNumero(){
        System.out.println("Que numero quieres eliminar?");
        int numero=sc.nextInt();
        String nombre=telefonosNombres.get(numero);
        telefonosNombres.remove(numero);
        System.out.println("El numero "+numero+" asociado al nombre "+nombre+" se ha eliminado correctamente");
    }
    public static void buscarNumero(){
        System.out.println("Que numero quieres buscar?");
        int numero=sc.nextInt();
        String nombre=telefonosNombres.get(numero);
        System.out.println("El numero "+numero+" asociado asocia al nombre "+nombre);
    }
    public static void borrarNombre(){
        /*System.out.println("Que nombre quieres eliminar?");
        String nombre=sc.nextLine();
        String numero=telefonosNombres.*/

    }
    public static void buscarNombre(){

    }
}
