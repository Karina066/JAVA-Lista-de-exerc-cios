package KarinaVitoria;

import java.util.Scanner;

public class KVSG19 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG19 - Programa que verifica se um número é primo. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = input.nextInt();

        int divisores = 0;


        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores++;
            }
        }


        if (divisores == 2) {
            System.out.println(numero + " é um número PRIMO.");
        } else {
            System.out.println(numero + " NÃO é um número primo.");
        }

        input.close();

    }
}
