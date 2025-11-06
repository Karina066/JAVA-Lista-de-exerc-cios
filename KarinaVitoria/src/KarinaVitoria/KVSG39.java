package KarinaVitoria;

import java.util.Scanner;

public class KVSG39 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG39 - Validar número entre 1 e 5 usando do...while ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = input.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println(" Número inválido! Tente novamente.\n");
            }

        } while (numero < 1 || numero > 5);

        System.out.println(" Número aceito: " + numero);
        input.close();
    }
}
