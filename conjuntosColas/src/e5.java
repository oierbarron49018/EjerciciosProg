import java.util.Scanner;

public class e5 {
    public static String[] especies = {"GATO", "PERRO", "RANA", "PAJARO", "CONEJO", "HAMSTER"};

    public static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }
    public static void menu(){
        boolean salir=false;
        do {
            System.out.println("---------");
            System.out.println("MENU");
            System.out.println("---------");
            System.out.println("1 - Ver especies aceptadas");
            System.out.println("2 - Agregar un nuevo animal al listado de rescatados");
            System.out.println("3 - Asignar un cuidador a un animal");
            System.out.println("4 - Pasar un animal a la cola de espera de adopcion");
            System.out.println("5 - Adoptar un animal");
            System.out.println("6 - Lista todos los animales y sus cuidadores actuales");
            System.out.println("7 - Salir");
            System.out.println("---------");
            int input = sc.nextInt();
            switch (input) {
                case 1 -> {
                    verEspecies();
                }
                case 2 -> {
                    agregarAnimal();
                }
                case 3 ->{
                    asignarCuidador();
                }
                case 4 -> {
                    pasarAnimal();
                }
                case 5 -> {
                    adoptarAnimal();
                }
                case 6 -> {
                    listarAnimalesCuidadores();
                }
                case 7 -> {
                    salir=true;
                }
            }
        }while (salir!=true);
    }
    public static void verEspecies(){

    }
    public static void agregarAnimal(){

    }
    public static void asignarCuidador(){

    }
    public static void pasarAnimal(){

    }
    public static void adoptarAnimal(){

    }
    public static void listarAnimalesCuidadores(){

    }
}
