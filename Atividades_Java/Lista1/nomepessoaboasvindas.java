// Exercicio 4

import java.util.Scanner;

public class nomepessoaboasvindas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: Stri");
        String nome = sc.nextLine();

        System.out.println("Boas-Vindas " + nome);
        sc.close();
    }
}
