package KarinaVitoria;

import java.util.Scanner;

public class KVSG20 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG20 - Programa que mostra os n primeiros termos da sequência de Fibonacci. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);

        System.out.print("Digite quantos termos da sequência de Fibonacci deseja ver: ");
        int n = input.nextInt();

        int primeiro = 0;
        int segundo = 1;

        System.out.println("Sequência de Fibonacci com " + n + " termos:");


        for (int i = 1; i <= n; i++) {
            System.out.print(primeiro + " ");

            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;
        }

        input.close();
    }
}
