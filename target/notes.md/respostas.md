>>## Respostas da atividade 

## Parte 1 
- O que muda na saída quando você escolhe Escola Pública ou Escola Privada?

  * Quando escolhemos entre escola pública e privada, o tipo de ensino muda, assim como o professor, o material didático e a forma de avaliação de cada escola.
## Parte 5 
>> ERRO NO CÓDIGO

```java
package br.com.escola;

public class EscolaTecnicaFactory implements EscolaFactory {

    @Override
    public Professor criarProfessor() {
        return new ProfessorEscolaTecnica();
    }

    @Override
    public MaterialDidatico criarMaterialDidatico() {
        return new MaterialEscolaPrivada(); 
    }

    @Override
    public Avaliacao criarAvaliacao() {
        return new AvaliacaoEscolaTecnica();
    }
}
```
*  O problema está em usar o material da escola privada dentro da EscolaTecnica, porque a fábrica da escola técnica estaria misturando um produto da escola privada com produtos da escola técnica. 
*  O problema é principalmente de projeto, pois a fábrica estaria misturando objetos de famílias diferentes, mas ainda pode compilar e funcionar.
* É simples corrigir, apenas colocar `MaterialTecnico` 

## Parte 6

Identifique os elementos do padrão

Complete a tabela:

| Elemento | Classe no projeto |
|---|---|
| Abstract Factory | `EscolaFactory` |
| Concrete Factory da escola pública | `EscolaPublicaFactory` |
| Concrete Factory da escola privada | `EscolaPrivadaFactory` |
| Concrete Factory da escola técnica | `EscolaTecnicaFactory` |
| Abstract Product Professor | `Professor`|
| Abstract Product Material | `MaterialDidatico` |
| Abstract Product Avaliação | `Avaliacao` |
| Cliente que utiliza a fábrica | `SalaDeAula` |

---
## Respostas 

### Pergunta 5 — Qual é a função da interface EscolaFactory?

* A `EscolaFactory` serve para definir o que toda fábrica de escola precisa criar. Como se fosse um contrato, assim todas as familias precisam ter tais características

### Pergunta 6 — Qual é a diferença entre `EscolaFactory` e `EscolaTecnicaFactory`?

* A `EscolaFactory` é uma interface que apenas define os métodos que todos devem seguir, já a EscolaTecnicaFactory é uma classe que implementa esses métodos e cria os objetos da escola técnica.

### Pergunta 7 — Por que `SalaDeAula` não precisa saber se está trabalhando com uma escola pública, privada ou técnica?

* Porque a SalaDeAula trabalha com a EscolaFactory, sem precisar saber qual fábrica específica está sendo usada. A fábrica é responsável por criar o professor, o material e a avaliação corretos para cada tipo de escola.

### Pergunta 8 — Qual vantagem existe em programar usando a interface `Professor`?

* A vantagem é que a SALADEAULA pode trabalhar com diferentes tipos de professores sem precisar depender de uma classe específica. 

### Pergunta 9 — Ao acrescentar `EscolaTecnicaFactory`, foi necessário modificar `SalaDeAula`? O que isso demonstra sobre o Abstract Factory?

* Não foi necessário mudar, porque ela já utiliza a interface `EscolaFactory`, mostra que o Abstract Factory facilita a inclusão de novos tipos de escola sem precisar alterar o funcionamento do cliente.