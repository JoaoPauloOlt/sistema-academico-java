package model;

import enums.Sexo;
import java.math.BigDecimal;

public class Professor extends Pessoa{

    private String especialidade;
    private BigDecimal salario;

    public Professor(String nome, int idade, Sexo sexo, String especialidade, BigDecimal salario){
        super(nome, idade, sexo);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void receberAumento(BigDecimal aumento){
        salario = salario.add(aumento);
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "nome='" + getNome() + '\'' +
                ", idade=" + getIdade() +
                ", sexo=" + getSexo() +
                ", especialidade='" + especialidade + '\'' +
                ", salario=" + salario +
                '}';
    }
}
