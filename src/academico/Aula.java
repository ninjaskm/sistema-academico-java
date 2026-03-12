package academico;

public class Aula {
    private String nome;
    private int duracao; 

    public Aula(String nome, int duracao) {
        if (duracao <= 0) {
            throw new IllegalArgumentException("Duração da aula deve ser maior que zero.");
        }
        this.nome = nome;
        this.duracao = duracao;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracao() {
        return duracao;
    }

    @Override
    public String toString() {
        return nome;
    }
}

