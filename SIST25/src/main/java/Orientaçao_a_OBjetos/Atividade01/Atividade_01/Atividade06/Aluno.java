package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade06;

public class Aluno {
    public String nome;
    public String matricula;
    public double[] notas = new double[3];
    public Aluno(String nomeAluno, String matriculaAluno, double[] notasAluno) {
        nome = nomeAluno;
        matricula = matriculaAluno;
        notas = notasAluno;
    }
    public double calcularMedia() {
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        return soma / notas.length;
    }
    public String verificarSituacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
    public void exibirRelatorio() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula " + matricula);
        System.out.println("Media Final " + calcularMedia());
        System.out.println("Situação " + verificarSituacao());
    }
}