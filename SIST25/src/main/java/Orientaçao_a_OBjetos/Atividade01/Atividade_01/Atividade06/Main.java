package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade06;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nomeDigitado = leitor.nextLine();

        System.out.print("Digite a matrícula: ");
        String matriculaDigitada = leitor.nextLine();

        double[] notasDigitadas = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notasDigitadas[i] = leitor.nextDouble();
        }

        Aluno aluno1 = new Aluno(nomeDigitado, matriculaDigitada, notasDigitadas);

        aluno1.exibirRelatorio();
    }
}

