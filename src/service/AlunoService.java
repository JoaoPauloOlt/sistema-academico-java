package service;

import model.Aluno;

public class AlunoService {

    public void matricular(Aluno aluno){
        System.out.println("Aluno " + aluno.getNome() + " matriculado com sucesso!");
    }

    public void exibirDados(Aluno aluno){
        System.out.println(aluno);
    }
}
