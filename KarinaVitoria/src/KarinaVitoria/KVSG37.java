package KarinaVitoria;

import java.util.Scanner;

public class KVSG37 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG37 - Soma até o número ser múltiplo de 10 usando do...while ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);
        int numero;
        int soma = 0;

        do {
            System.out.print("Digite um número: ");
            numero = input.nextInt();
            soma += numero; 

        } while (numero % 10 != 0);

        System.out.println(" Você digitou um múltiplo de 10!");
        System.out.println(" Soma total dos números digitados: " + soma);

        input.close();
    }
}
