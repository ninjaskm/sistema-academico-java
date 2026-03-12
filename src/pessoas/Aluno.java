package pessoas;

import java.util.ArrayList;
import java.util.List;
import matricula.Matricula;

public class Aluno extends Pessoa {

    private List<Matricula> matriculas = new ArrayList<>();

    public Aluno(String nome, String idade ,String email) {
        super(nome, idade ,email);
    }

    public void adicionarMatricula(Matricula m) {
        matriculas.add(m);
    }

    public List<Matricula> getMatriculas() {
        return new ArrayList<>(matriculas);
    }

    @Override
    public void exibirDados() {
        System.out.println("Aluno: " + getNome() + ", Idade:" + getIdade() + " Email:" + getEmail());
    }
}
