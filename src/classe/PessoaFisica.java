package classe;

 class PessoaFisica extends Pessoa {
     private int cpf;

     //construtor
     public PessoaFisica(String nome, int cpf) {
         super(nome);
         this.cpf = cpf;
     }


     //getter e setter

     public int getCpf() {
         return cpf;
     }

     public void setCpf(int cpf) {
         this.cpf = cpf;
     }
    //método
     public void mostrar(){
         String cpfString = String.format("%011d", this.cpf);
         cpfString.replaceFirst("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");

         System.out.println("Nome: "+ getNome()+ "\tCpf: "+cpfString);
     }
 }
