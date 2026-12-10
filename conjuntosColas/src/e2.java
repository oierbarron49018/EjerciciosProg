import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class e2 {
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {

        boolean continuar=true;
        DateTimeFormatter formato = DateTimeFormatter . ofPattern ("dd/MM/yyyy");

        Queue<String > productos = new LinkedList<>();
        Queue<LocalDate > fechas = new LinkedList<>();

        do{
            System.out.println("Introduce el nombre del producto:");
            String producto=sc.nextLine();

            System.out.println("Introduce la fecha de caducidad:");
            String fechaString=sc.nextLine();
            LocalDate fecha = LocalDate .parse(fechaString , formato);


            productos.add(producto);
            fechas.add(fecha);

            System.out.println("Quieres añadir otro producto? (S/N)");
            char seguir=sc.nextLine().trim().toUpperCase().charAt(0);
            if (seguir == 'N') {
                continuar=false;
            }
        }while(continuar);
    }
}
