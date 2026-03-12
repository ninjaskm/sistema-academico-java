package matricula;

import java.util.ArrayList;
import java.util.List;

import pessoas.Aluno;
import academico.Aula;
import academico.Curso;
import excecoes.TempoEstudadoInsuficienteException;

public class Matricula {

    private Aluno aluno;
    private Curso curso;
    private List<Aula> aulasConcluidas = new ArrayList<>();

    public Matricula(Aluno aluno, Curso curso) {
        this.aluno = aluno;
        this.curso = curso;
        
      
    }
    public double getPorcentagemConcluida() {
        int totalAulas = curso.getAulas().size();
        int concluidas = aulasConcluidas.size();

        if (totalAulas == 0) return 0.0; 

        return (double) concluidas / totalAulas * 100;
    }

    public void exibirProgresso() {
        double porcentagem = getPorcentagemConcluida();
        System.out.printf("Progresso de %s no curso %s: %.1f%%\n",
                aluno.getNome(), curso.getNomeCurso(), porcentagem);
    }


    public void concluirAula(Aula aula, int tempoEstudado) throws TempoEstudadoInsuficienteException  {
        if (tempoEstudado < aula.getDuracao()) {
            throw new TempoEstudadoInsuficienteException("Tempo insuficiente para concluir a aula: " + aula.getNome());
        } else {
            aulasConcluidas.add(aula);
            System.out.println("Aula concluída por " + aluno.getNome() + ": " + aula.getNome());
        }
    }
    

    public List<Aula> getAulasConcluidas() {
        return new ArrayList<>(aulasConcluidas);
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    @Override
    public String toString() {
        return "Aluno: " + aluno.getNome() + " matriculado no curso: " + curso.getNomeCurso();
    }
}