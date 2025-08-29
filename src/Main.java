import classe.Aluno;
import classe.Pessoa;
import classe.Professor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Osmane",123456, "14");
        Aluno a2 = new Aluno("Jair Bolsonaro",7891011, "17");

        Professor p1 = new Professor("Italo santos",6969624, 246901);

        a1.mostrar();
        System.out.println("\n");
        a2.mostrar();
        System.out.println("\n");
        p1.mostrar();
    }
}