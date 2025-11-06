package KarinaVitoria;

import java.util.Scanner; 

public class KVSG12 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG12 - Programa que mostra a tabuada de um número usando FOR. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = input.nextInt();

        System.out.println("Tabuada do " + numero + ":");


        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        System.out.println("Fim da tabuada!");
        input.close(); 
    }
}
