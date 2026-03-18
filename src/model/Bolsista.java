package model;

import enums.Sexo;

public class Bolsista extends Aluno {

    private float bolsa;

    public Bolsista(String nome, int idade, Sexo sexo, int matricula, String curso, float bolsa){
        super(nome, idade, sexo, matricula, curso);
        this.bolsa = bolsa;
    }

    public void renovarBolsa(){
        System.out.println("Bolsa renovada para " + getNome());
    }

    @Override
    public String pagarMensal(){
        return getNome() + " é bolsista! Desconto de " + bolsa + "% aplicado.";
    }

    public float getBolsa() {
        return bolsa;
    }

    public void setBolsa(float bolsa) {
        this.bolsa = bolsa;
    }
}
