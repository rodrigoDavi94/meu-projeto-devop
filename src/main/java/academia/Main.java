package academia;

public class Main {
    public static void main(String[] args) {
        System.out.println("🏋️  Academia Fitness - Sistema Iniciado!");
        System.out.println("Desenvolvido por: RodrigoDavi94");
    }
    package academia;

public class Aluno {
    private String nome;
    private int idade;
    private String plano;
    
    public Aluno(String nome, int idade, String plano) {
        this.nome = nome;
        this.idade = idade;
        this.plano = plano;
    }
    
    @Override
    public String toString() {
        return "Aluno: " + nome + " (" + idade + " anos) - Plano: " + plano;
    }
}
}
