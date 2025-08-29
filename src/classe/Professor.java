package classe;

public class Professor extends PessoaFisica{
    protected int matricula;

    //Contrutor
    public Professor(String nome, int cpf, int matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    //Getter e Setter
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void mostrar(){

        System.out.println("Nome: "+ getNome()+ "\tCpf: "+getCpf());
    }


}
