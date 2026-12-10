import java.util.ArrayList;
import java.util.Scanner;

public class e1 {
    public static ArrayList<Double> listaNumeros=new ArrayList<>();
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        boolean salir=false;
        do{
            System.out.println("Introducir numero:");
            double num=sc.nextDouble();
            sc.nextLine();
            listaNumeros.add(num);
            System.out.println("Añadir otro numero S/N");
            char seguir=sc.nextLine().trim().toUpperCase().charAt(0);
            if (seguir == 'N') {
                salir=true;
            }
        }while (salir!=true);
        System.out.println(listaNumeros);
        menu();
    }
    public static void menu(){
        char op;
        do{
            sc.nextLine();
            System.out.println("Menu");
            System.out.println("A - Minimo MAximo");
            System.out.println("B - Buscar Valor");
            System.out.println("C - Buscar y Borrar");
            System.out.println("D - Convertir");
            System.out.println("E - Mostrar Cantidad");
            System.out.println("F - Insertar Elemento");
            System.out.println("G - Insertar Posicion");
            System.out.println("H - Borrar Posicion");
            System.out.println("I - Suma y Media");
            System.out.println("X - \uD80D\uDC0D\uD80C\uDD53 \uD80C\uDFDE");
            op=sc.nextLine().trim().toUpperCase().charAt(0);
            switch (op){
                case 'A'-> minMax();
                case 'B'-> buscarValor();
                case 'C'-> buscarBorrar();
                case 'D'-> convertir();
                case 'E'-> mostrarCantidad();
                case 'F'-> insertarElemento();
                case 'G'-> insertarPosicion();
                case 'H'-> borrarPosicion();
                case 'I'-> sumaMedia();
            }
        }while(op!='X');
    }
    public static void minMax(){
        double max=listaNumeros.get(0);
        double min=listaNumeros.get(0);
        for (int i = 1; i < listaNumeros.size(); i++) {
            if (max<listaNumeros.get(i)){
                max=listaNumeros.get(i);
            }
            if (min>listaNumeros.get(i)){
                min=listaNumeros.get(i);
            }
        }
        System.out.println("El numero mas pequeño es el "+min+" y el mas grade es el "+max);
    }
    public static void buscarValor(){
        System.out.println("Introduce el valor:");
        double valor=sc.nextDouble();
        boolean existe=listaNumeros.contains(valor);
        if (existe == true) {
            for (int i = 0; i < listaNumeros.size(); i++) {
                if (valor == listaNumeros.get(i)) {
                    System.out.println("El "+valor+" se encuentra en la posicion "+i);
                }
            }
        }else{
            System.out.println("El numero introducido no figura en la lista");
        }
    }
    public static void buscarBorrar(){
        System.out.println("Introduce el valor:");
        double valor=sc.nextDouble();
        boolean existe=listaNumeros.contains(valor);
        if (existe == true) {
            for (int i = 0; i < listaNumeros.size(); i++) {
                if (valor == listaNumeros.get(i)) {
                    listaNumeros.remove(i);
                    System.out.println("El numero "+valor+" con entrada "+i+" se a eliminado correctamente");
                }
            }
        }else{
            System.out.println("El numero introducido no figura en la lista");
        }
    }
    public static void convertir(){
        System.out.println("Quieres convertir el ArrayList a Array? (S/N)");
        char input=sc.nextLine().toUpperCase().charAt(0);
        if (input == 'S') {
            Double[] listaArray=listaNumeros.toArray(new Double[0]);
        }
    }
    public static void mostrarCantidad(){
        boolean vacio=listaNumeros.isEmpty();
        if (vacio == true) {
            System.out.println("La lista esta vacia");
        }else{
            System.out.println("La lista contiene "+listaNumeros.size()+" entradas");
        }
    }
    public static void insertarElemento(){
        System.out.println("Introduce el valor");
        double valor=sc.nextDouble();
        listaNumeros.add(valor);
    }
    public static void insertarPosicion(){
        System.out.println("Introduce el valor");
        double valor=sc.nextDouble();
        System.out.println("Introduce la posicion");
        int pos=sc.nextInt();
        listaNumeros.add(pos, valor);
    }
    public static void borrarPosicion(){
        System.out.println("Introduce la posicion");
        int pos=sc.nextInt();
        listaNumeros.remove(pos);
    }
    public static void sumaMedia(){
        double suma=0;
        for (int i = 0; i < listaNumeros.size(); i++) {
            suma=suma+listaNumeros.get(i);
        }
        double media=suma/listaNumeros.size();
        System.out.println("La suma total de todos los numeros es: "+suma);
        System.out.println("La media total de todos los numeros es: "+media);
    }
}
