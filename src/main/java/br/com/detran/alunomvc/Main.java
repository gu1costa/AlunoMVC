package br.com.detran.alunomvc;

public class Main {
    public static void main(String[] args) {
        AlunoService service = new AlunoService();
        AlunoController controller = new AlunoController(service);

        Aluno aluno1 = new Aluno(1, "Guilherme", 0, 0);

        controller.adicionarNotas(aluno1, 7.5, 3.2);

        System.out.println("Nome do aluno: " + aluno1.getNome());
        System.out.println("Primeira nota: " + aluno1.getNota1());
        System.out.println("Segunda nota: " + aluno1.getNota2());
        System.out.println("Média: " + controller.calcularMedia(aluno1));
        System.out.println("Aprovação: " + controller.estaAprovado(aluno1));
    }
}
