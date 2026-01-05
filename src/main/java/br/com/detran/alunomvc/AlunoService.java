package br.com.detran.alunomvc;

public class AlunoService{
    public void adicionarNotas(Aluno aluno, double nota1, double nota2){
        aluno.setNota1(nota1);
        aluno.setNota2(nota2);
    }

    public double calcularMedia(Aluno aluno){
        return (aluno.getNota1() + aluno.getNota2())/2;
    }

    public boolean estaAprovado(Aluno aluno){
        if(calcularMedia(aluno) >= 7){
            return true;
        } else {
            return false;
        }
    }
}

