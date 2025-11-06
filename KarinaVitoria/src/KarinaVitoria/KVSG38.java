package KarinaVitoria;

import java.util.Scanner;

public class KVSG38 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG38 - Confirmar saída com 's' usando do...while ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);
        char resposta;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Ver uma mensagem legal");
            System.out.println("2 - Fazer nada ");
            System.out.println("3 - Sair");
            System.out.print("Deseja sair do programa? (s/n): ");
            resposta = input.next().toLowerCase().charAt(0);

            if (resposta != 's') {
                System.out.println(" Programa continuará executando...");
            }

        } while (resposta != 's');


        input.close();
    }
}
