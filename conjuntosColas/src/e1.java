import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class e1 {
    public static Scanner sc=new Scanner(System.in);
    public static String nombre;
    public static String posicion;
    public static Set<String> porteros = new HashSet<>(Set.of("LuisLastra", "KissFM", "LaylaRoss"));
    public static Set<String> defensas = new HashSet<>(Set.of("OfertaDinero", "AtaPerro", "LosMundosDePaco"));
    public static Set<String> delanteros = new HashSet<>(Set.of("JoseviPistolerevi", "AngelGaitan", "AndreaColas"));
    public static Set<String> mediocampistas = new HashSet<>(Set.of("JoseVarasSelga", "AbuelilloDelfin", "LauritaDinamita"));

    public static void main(String[] args) {
        boolean exit=false;
        do {
            mostrarJugadores();
            System.out.println("Que accion quieres llevar a cabo?");
            System.out.println("1 - Dar de alta");
            System.out.println("2 - Dar de baja");
            System.out.println("3 - Modificar datos");
            System.out.println("4 - Salir");
            System.out.println("------------------------");
            int input = sc.nextInt();
            sc.nextLine();
            switch (input) {
                case 1 -> darDeAlta();
                case 2 -> darDeBaja();
                case 3 -> modificarDatos();
                case 4 -> exit = true;
            }
        }while(exit==false);
    }
    public static void  mostrarJugadores(){
        System.out.println("Mercado de fichajes de invierno");
        System.out.println("------------------------");
        System.out.println("Porteros: " + porteros);
        System.out.println("Defensas: " + defensas);
        System.out.println("Mediocampistas: " + mediocampistas);
        System.out.println("Delanteros: " + delanteros);
        System.out.println("------------------------");
    }
    public static void pedirDatos(){

        System.out.println("Introduce el nombre del jugador:");
        nombre=sc.nextLine();
        System.out.println("Portero - POR");
        System.out.println("Defensa - DEF");
        System.out.println("Delantero - DEL");
        System.out.println("Mediocampo - MED");
        posicion=sc.nextLine();
    }
    public static void darDeAlta(){
        pedirDatos();
        switch (posicion){
            case "POR" -> porteros.add(nombre);
            case "DEF" -> defensas.add(nombre);
            case "DEL" -> delanteros.add(nombre);
            case "MED" -> mediocampistas.add(nombre);
        }
    }
    public static void darDeBaja(){
        pedirDatos();
        switch (posicion){
            case "POR" -> porteros.remove(nombre);
            case "DEF" -> defensas.remove(nombre);
            case "DEL" -> delanteros.remove(nombre);
            case "MED" -> mediocampistas.remove(nombre);
        }
    }
    public static void modificarDatos(){
        pedirDatos();
        System.out.println("Nombre actualizado del jugador:");
        String nombreMod=sc.nextLine();
        switch (posicion){
            case "POR" -> {
                porteros.remove(nombre);
                porteros.add(nombreMod);
            }
            case "DEF" -> {
                defensas.remove(nombre);
                defensas.add(nombreMod);
            }
            case "DEL" -> {
                delanteros.remove(nombre);
                delanteros.add(nombreMod);
            }
            case "MED" -> {
                mediocampistas.remove(nombre);
                mediocampistas.add(nombreMod);
            }
        }
    }
}
