package br.com.escola;

public class EscolaTecnicaFactory implements EscolaFactory {

    @Override
    public Professor criarProfessor() {
        return new ProfessorTecnico();
    }

    @Override
    public MaterialDidatico criarMaterialDidatico() {
        return new MaterialTecnico();
    }

    @Override
    public Avaliacao criarAvaliacao() {
        return new AvaliacaoEscolaTecnica();
    }
}