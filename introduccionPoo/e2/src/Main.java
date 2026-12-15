import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        Map<Integer, Alumno> agenda=new HashMap<>();

        System.out.println("Cuantos alumnos vas a registrar?");
        int cantidad=sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Introduce el codigo del alumno:");
            int codigo=sc.nextInt();
            sc.nextLine();
            System.out.println("Nombre:");
            String nombre=sc.nextLine();
            System.out.println("Domicilio:");
            String domicilio=sc.nextLine();
            System.out.println("Telefono:");
            String telefono=sc.nextLine();

            Alumno nuevoAlumno=new Alumno(codigo, nombre, domicilio, telefono);
            agenda.put(codigo, nuevoAlumno);
        }
        System.out.println("Consultar alumno");
        System.out.println("Introduce el codigo del alumno que deseas buscar:");
        int busqueda=sc.nextInt();
        sc.nextLine();

        Alumno alumnoEncontrado = agenda.get(busqueda);

        if (alumnoEncontrado != null) {
            System.out.println(alumnoEncontrado);
        }else{
            System.out.println("No hay ningun alumno con ese codigo");
        }
    }
}