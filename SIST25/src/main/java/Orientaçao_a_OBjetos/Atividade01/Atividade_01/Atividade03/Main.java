package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade03;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite o valor da base");
        double valorBase = sc.nextDouble();
        System.out.println("digite o valor da altura");
        double ValorAltura = sc.nextDouble();

        double resultado = valorBase * ValorAltura;
        System.out.printf("O Resultado e "+ resultado);



    }
}
