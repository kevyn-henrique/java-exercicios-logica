// Exercicio 5

import java.util.Scanner;

public class idadepessoasdiasvividos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua idaide: ");
        int idade = sc.nextInt();
        int calculo = idade * 365;

        System.out.println(calculo + " Dias");
        sc.close();
    }
}
