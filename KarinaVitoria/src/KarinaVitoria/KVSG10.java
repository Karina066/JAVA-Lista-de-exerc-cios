package KarinaVitoria;

import java.util.Scanner; 

public class KVSG10 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG10 - Programa que verifica se um ano é bissexto. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);  

        System.out.print("Digite um ano: ");
        int ano = input.nextInt();


        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println("O ano " + ano + " é BISSEXTO.");
        } else {
            System.out.println("O ano " + ano + " NÃO é bissexto.");
        }

        input.close(); 
    }
}
