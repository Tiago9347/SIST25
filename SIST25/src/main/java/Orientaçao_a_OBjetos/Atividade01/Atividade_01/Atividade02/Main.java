package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade02;

public class Main {
    public static void main(String[] args) {
        cachorro c1 = new cachorro();

        c1.nome = "Tobi ";
        c1.raca = " Labrador";
        c1.idade = 5;



        System.out.println(c1.latir());

        cachorro c2 = new cachorro();

        c2.nome = "Max ";
        c2.raca = " Pastor Alemao";
        c2.idade = 9;


        System.out.println(c2.latir());
    }
}