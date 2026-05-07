package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade01;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Lampada lamp = new Lampada();

        String resultadoLampada = lamp.verificador();

        System.out.println(resultadoLampada);
    }
}
