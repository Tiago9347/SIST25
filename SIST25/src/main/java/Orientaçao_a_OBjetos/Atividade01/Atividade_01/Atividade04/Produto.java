package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade04;

public class Produto {
    public String nome;
    public double preco;
    public int quantidadeEstoque;

    public Produto(String nomeInicial, double precoInicial, int qtdInicial) {
        nome = nomeInicial;
        preco = precoInicial;
        quantidadeEstoque = qtdInicial;
    }

    public void exibirResumo() {
        double valorTotal = preco * quantidadeEstoque;
        System.out.println("Nome: " + nome);
        System.out.println("Preço Unitário: R$ " + preco);
        System.out.println("Quantidade em Estoque: " + quantidadeEstoque);
        System.out.println("Valor Total em Estoque: R$ " + valorTotal);
    }
}

