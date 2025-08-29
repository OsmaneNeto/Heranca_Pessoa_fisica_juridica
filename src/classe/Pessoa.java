package classe;

public abstract class Pessoa {
    private String nome;

    //construtor
    public Pessoa(String nome) {
        this.nome = nome;
    }

    //construtor vazio
    public Pessoa() {
    }

    //Getter and setter
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
