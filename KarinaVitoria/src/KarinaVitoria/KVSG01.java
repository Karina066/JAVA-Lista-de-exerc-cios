package KarinaVitoria;

import java.util.Scanner;  // Import obrigatório

public class KVSG01 {
    public static void main(String[] args) {
    	
    	System.out.println(" ******************** ");
    	System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
    	System.out.println(" Classe KVSG01 - Descrição do programa... ");
    	System.out.println(" ******************** ");
       
    	Scanner input = new Scanner(System.in);  // Correto

        System.out.print("Digite um número: ");
        double numero = input.nextDouble();

        if (numero > 0) {
            System.out.println("O número é POSITIVO.");
        } else if (numero < 0) {
            System.out.println("O número é NEGATIVO.");
        } else {
            System.out.println("O número é ZERO.");
        }

        input.close();
    }
}
