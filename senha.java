import java.util.Scanner;

public class senha {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int senha = sc.nextInt(); 

        System.out.println("Digite sua senha: ");

        if (senha == 1234){
            System.out.println("Seja bem-vindo! ");
        }else{
            System.out.println("Acesso negado");
        }

        sc.close();

    }
    
}
