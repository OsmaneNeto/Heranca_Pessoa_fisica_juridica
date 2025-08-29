package classe;

public class Aluno extends PessoaFisica {
    protected String ra;

    //Construtor
    public Aluno(String nome, int cpf, String ra) {
        super(nome, cpf);
        this.ra = ra;
    }

    //Getter e setter


    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public void mostrar(){
        System.out.println("\n Mostrar da Super classe");
        super.mostrar();//utilizando o super você referência a Super Classe no caso Pessoa Física
        System.out.println("\n Mostrar da classe");
        System.out.println("\nNome: "+ this.getNome() + "\nCpf: "+ this.getCpf() + "\nRa: "+ this.getRa());
    };
}
