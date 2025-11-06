package KarinaVitoria;

public class KVSG18 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG18 - Programa que mostra os múltiplos de 3 entre 1 e 30. ");
        System.out.println(" ******************** ");

        System.out.println("Múltiplos de 3 entre 1 e 30:");


        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }

    }
}
