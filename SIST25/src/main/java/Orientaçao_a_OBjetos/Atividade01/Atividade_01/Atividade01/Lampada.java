package Orientaçao_a_OBjetos.Atividade01.Atividade_01.Atividade01;

public class Lampada {
    private boolean ligada;

    public void ligar() {
        ligada = true;
    }

    public void desligada() {
        ligada = false;
    }
    public String verificador(){
        if (ligada){
            return "Lampada ligada";
        }else {
            return "Lampada desligada";
        }
    }
}
