import java.util.Scanner;

public class e1_5 {
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        char[] abecedario ={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };
        System.out.println("Introduce el texto:");
        String texto=sc.nextLine().toUpperCase();
        StringBuilder sb = new StringBuilder(texto);
        for (int j = 0; j < abecedario.length; j++) {
            int contadorLetra=0;
            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i)==(abecedario[j])) {
                    contadorLetra++;
                }
            }
            if (contadorLetra > 0) {
                sb.append("\n"+abecedario[j]+" - "+contadorLetra);
            }
        }
        System.out.println(sb);
    }
}