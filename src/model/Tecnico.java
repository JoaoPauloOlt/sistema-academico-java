package model;

import enums.Sexo;

public class Tecnico extends Aluno{

    private int registroProfissional;

    public Tecnico(String nome, int idade, Sexo sexo, int matricula, String curso, int registroProfissional){
        super(nome, idade, sexo, matricula, curso);
        this.registroProfissional = registroProfissional;
    }

    public void praticar(){
        System.out.println(getNome() + "Está praticando.");
    }

    public int getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(int registroProfissional) {
        this.registroProfissional = registroProfissional;
    }
}
