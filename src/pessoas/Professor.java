package pessoas;
import academico.Aula;
import academico.Curso;
import interfaces.Autenticavel;

public class Professor extends Pessoa implements Autenticavel {

    private String materia;
    private String senha;
    public Professor(String nome, String idade, String materia ,String email,String senha) {
        super(nome, idade ,email);
        this.materia = materia;
        this.senha = senha;
    }
    public Curso criarCurso(String nome) {
        return new Curso(nome);
    }

    public Aula criarAula(String titulo) {
        return new Aula(titulo, 3000 ); //50min
    }
    public String getMateria() {
        return materia;
    }
    public Aula criarAula(String titulo, int duracao) {
        return new Aula(titulo, duracao);
    }
    
    @Override
    public void exibirDados() {
        System.out.println("Professor: " + getNome() + ", Idade:" + getIdade() + ", Matéria:" + materia + "Email:" + getEmail());
    }
    @Override
    public boolean autenticar(String senhadigitada) {
    	return this.senha.equals(senhadigitada);
    }
    
    }