import java.util.Scanner;

public class e1_6 {
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        int[] codigos={10, 23, 30, 47, 55, 65,135,256, 526, 663};
        int input=0;
        int res=0;
        do{
            System.out.println("Codigo producto: (-1 para salir)");
            int codigo=sc.nextInt();
            for (int i = 0; i < codigos.length && res!=1; i++) {
                if (codigo==codigos[i]) {
                    res = 1;
                }

            }
        }while(input!=-1);
    }
}
    