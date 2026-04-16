import java.util.Scanner;

public class FaixaValores {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = sc.nextInt();

        if (numero >= 10 && numero <= 20){
            System.out.println("Valor aceito");
        }else{
            System.out.println("Valor fora da faiza");
        }

        sc.close();
    }
}
