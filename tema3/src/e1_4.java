import java.util.Scanner;

public class e1_4 {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String[] meses={"enero", "febrero", "marzo", "anotop at"};
        String input="";
        int res = 0;
        do {
            System.out.println("Introduce tu mes");
            input = sc.nextLine();
            for (int i = 0; i < meses.length && res!=1; i++) {
                if (input.equalsIgnoreCase(meses[i])) {
                    res = 1;
                }
            }
            if (res == 1) {
                System.out.println("el mes es correcto");
            } else {
                System.out.println("el mes es incorrecto");
            }
        }while(res==0);
    }
}