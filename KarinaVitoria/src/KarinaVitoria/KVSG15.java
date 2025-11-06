package KarinaVitoria;

import java.util.Scanner;

public class KVSG15 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG15 - Programa que calcula o fatorial de um número. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = input.nextInt();

        int fatorial = 1;


        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.println("O fatorial de " + numero + " é: " + fatorial);

        input.close();
    }
}
