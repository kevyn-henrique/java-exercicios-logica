// Exercicio 7

import java.util.Scanner;

public class NumeroMaior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        double numero1 = sc.nextDouble();
        System.out.println("Digite o segundo número: ");
        double numero2 = sc.nextDouble();

        if (numero1 > numero2) {
            System.out.println("O primeiro número é o maior");
        } else if (numero2 > numero1) {
            System.out.println("O segundo número é o maior");
        } else {
            System.out.println("Os números são iguais");
        }
        sc.close();
    }
    
}
