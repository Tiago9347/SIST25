package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade08;

public class Funcionario {public String nome;
    public double salarioMensal;

    public double aumento() {
        salarioMensal = (salarioMensal * 10) /100;
        return salarioMensal;
    }
}

