// Exercicio 10

import java.util.Scanner;

public class NotasAprovadoReprovado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Digite sua segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.print("Digite sua terceira nota: ");
        double nota3 = sc.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        if (media >= 7) {
            System.out.print("Aprovado");
        } else {
            System.out.print("Reprovado");
        }
        sc.close();
    }
}