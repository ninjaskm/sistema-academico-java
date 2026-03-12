package pessoas;

public abstract class Pessoa  {
	
    private String nome;
    private String idade;
    private String email;

    public Pessoa(String nome, String idade ,String email) {
    	
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getIdade() {
        return idade;
    }
    public String getEmail() {
        return email;
    }

    public abstract void exibirDados();
}
