import java.util.Scanner;

public class Main {
          public static void main(String[] args) {

            int anoNascimento;
            int anoAtual;



            Scanner sc = new Scanner( System.in);
            System.out.println("Digite o ano de nascimento:");

            anoNascimento = sc.nextInt();


            System.out.println("Digite o ano atual");
            anoAtual = sc.nextInt();

            int idade =  anoAtual - anoNascimento;


            System.out.println("Você tem "+ idade + " anos");


        }
    }
