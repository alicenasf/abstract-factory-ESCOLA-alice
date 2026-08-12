package br.com.escola;

public class ProfessorTecnico implements Professor {
    @Override
    public void apresentar() {
        System.out.println("Professor técnico se apresenta à turma.");
    }
    @Override
    public void ensinar() {
        System.out.println("Ensino com atividades práticas e uso de laboratório.");
    }
    
}
