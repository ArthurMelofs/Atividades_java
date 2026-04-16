import java.util.Scanner;

public class multiplo_de_5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();

        if (numero % 5 == 0){
            System.out.println("Esse número é múltiplo de 5");
        }else{
            System.out.println("Esse número não é múltiplo de 5");
        }

        sc.close();
    }
}
