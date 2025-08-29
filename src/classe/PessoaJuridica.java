package classe;

public class PessoaJuridica extends Pessoa{
    public String cnpj;
    //Construtor


    public PessoaJuridica(String nome, String cnpj) {
        super(nome);
        this.cnpj = cnpj;
    }



    //Getters e Setters
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    //Método
    public void mostrar(){
        System.out.println("Nome: "+ getNome()+ "\tcnpj: "+this.cnpj);
    };
}



