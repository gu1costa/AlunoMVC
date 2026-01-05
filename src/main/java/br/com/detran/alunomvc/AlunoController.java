package br.com.detran.alunomvc;

public class AlunoController {

    private AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    public void adicionarNotas(Aluno aluno, double nota1, double nota2){
        service.adicionarNotas(aluno, nota1, nota2);
    }

    public double calcularMedia(Aluno aluno){
        return service.calcularMedia(aluno);
    }

    public boolean estaAprovado(Aluno aluno){
        return service.estaAprovado(aluno);
    }
}
