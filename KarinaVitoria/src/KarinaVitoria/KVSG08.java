package KarinaVitoria;

import java.util.Scanner;  

public class KVSG08 {
    public static void main(String[] args) {

        System.out.println(" ******************** ");
        System.out.println("* Aluno: Karina Vitória Souza Gontijo - RA ? ");
        System.out.println("* Classe KVSG08 - Programa de login simples. ");
        System.out.println(" ******************** ");

        Scanner input = new Scanner(System.in);  


        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        System.out.print("Digite o nome de usuário: ");
        String usuario = input.nextLine();

        System.out.print("Digite a senha: ");
        String senha = input.nextLine();


        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido! Bem-vindo, " + usuario + "!");
        } else {
            System.out.println("Usuário ou senha incorretos. Tente novamente.");
        }

        input.close(); 
    }
}
