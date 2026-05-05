import java.io.Serializable;

public class PessoaExercicio3 implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private int idade;

    public PessoaExercicio3(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade;
    }
}