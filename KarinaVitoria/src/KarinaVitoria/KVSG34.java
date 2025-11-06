package KarinaVitoria;

import java.util.Scanner;

public class KVSG34 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG34 - Pedir senha até acertar usando do...while ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = input.nextInt();

            if (senha != 1111) {
                System.out.println("Senha incorreta! Tente novamente.\n");
            }

        } while (senha != 1111);

        System.out.println("Acesso liberado!");
        input.close();
    }
}
