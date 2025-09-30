package ConceitosOrientacao;

public class Principal {

    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        Professor professor = new Professor();

        aluno.setNome("Thomaz");
        aluno.text = 9;
        aluno.prova = 10;

        System.out.println(aluno.getNome());
        System.out.println(aluno.getMedia());

        professor.setNome("Thomaz Prof");
        professor.setSalario(1000);
        
        System.out.println(professor.getNome());
        System.out.println(professor.getInss());
        System.out.println(professor.getSalarioLiquido());

    }
}
