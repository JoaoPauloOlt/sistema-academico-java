package model;

import enums.Sexo;
import interfaces.Pagamento;

public class Aluno extends Pessoa implements Pagamento {

    private int matricula;
    private String curso;

    public Aluno(String nome, int idade, Sexo sexo, int matricula, String curso){
        super(nome, idade, sexo);
        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public String pagarMensal(){
        return "Pagando realizado pelo aluno " + getNome();
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString(){
        return "Aluno{" +
                "nome='" + getNome() + '\'' +
                ", idade=" + getIdade() +
                ", sexo=" + getSexo() +
                ", curso='" + curso + '\'' +
                ", matricula=" + matricula +
                '}';
    }
}
