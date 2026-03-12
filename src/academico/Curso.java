package academico;

import java.util.ArrayList;
import java.util.List;

import matricula.Matricula;
import pessoas.Aluno;

public class Curso {

    private final String nomeCurso;
    private final List<Aula> aulas = new ArrayList<>();
    private final List<Matricula> matriculas = new ArrayList<>();

    public Curso(String nomeCurso) {
        if (nomeCurso == null || nomeCurso.isBlank()) {
            throw new IllegalArgumentException("Nome do curso não pode estar vazio.");
        }
        this.nomeCurso = nomeCurso;
    }

    public void adicionarAula(Aula a) {
        aulas.add(a);
    }

    public void remover(Aula a) {
        aulas.remove(a);
        System.out.println("Aula removida do curso " + nomeCurso + ": " + a.getNome());
    }
    

    public Matricula matricularAluno(Aluno aluno) {
        for (Matricula m : matriculas) {
            if (m.getAluno().equals(aluno)) {
                throw new RuntimeException("Aluno já matriculado neste curso.");
            }
        }
        Matricula m = new Matricula(aluno, this);
        matriculas.add(m);
        return m;
    }

    public List<Matricula> getMatriculas() {
        return new ArrayList<>(matriculas);
    }

    public List<Aula> getAulas() {
        return new ArrayList<>(aulas);
    }

    public String getNomeCurso() {
        return nomeCurso;
    }
}