package ConceitosOrientacao;

public class Aluno extends Pessoa{
    String nome;
    double teste, prova;
    int text;

    public double getTeste() {
        return teste;
    }

    public double getProva() {
        return prova;
    }

    public void setProva(double prova) {
        this.prova = prova;
    }

    double getmedia() {
        return (teste+prova)/2;
    }
}
