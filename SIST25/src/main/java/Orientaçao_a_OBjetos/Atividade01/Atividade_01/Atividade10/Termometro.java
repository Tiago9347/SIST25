package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade10;

public class Termometro {
    public double celsius;
    public int opcao;

    public double fahrenheit() {
        celsius = (celsius * 5/9) +32;
        return celsius;
    }
    public double Kelvin() {
        celsius = celsius + 273.15;
        return celsius;
    }
}

