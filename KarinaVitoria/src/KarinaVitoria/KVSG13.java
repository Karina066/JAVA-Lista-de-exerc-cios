package KarinaVitoria;

public class KVSG13 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG13 - Programa que soma os 100 primeiros números naturais. ");
        System.out.println(" ******************** ");

        int soma = 0;


        for (int i = 1; i <= 100; i++) {
            soma = soma + i;
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);
        System.out.println("Fim do programa!");
    }
}
