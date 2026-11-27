import java.util.Scanner;

public class e1_3 {
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        String[] abecedario ={"a", "b", "c", "d", "e", "f", "g", "h", "i", "j"};
        StringBuilder conjunto=new StringBuilder();
        int input=0;
        do {
            System.out.println("Introduce tu numero 0-9 (-1 para salir)");
            input = sc.nextInt();
            if (input>=0 && input<abecedario.length) {
                conjunto.append(abecedario[input]);
                sc.nextLine();
            }
        }while(input != -1);
        System.out.println(conjunto);
    }
}
