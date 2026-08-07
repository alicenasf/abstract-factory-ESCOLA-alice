# Abstract Factory em um ambiente escolar

Este projeto demonstra o padrão de projeto **Abstract Factory** usando dois tipos de escola:

- Escola pública
- Escola privada

Cada fábrica cria uma família de objetos compatíveis:

- Professor
- Material didático
- Avaliação

## Ideia principal

A classe `SalaDeAula` não precisa saber qual classe concreta será criada.

Ela trabalha apenas com a interface `EscolaFactory`.

```java
public SalaDeAula(EscolaFactory factory) {
    this.professor = factory.criarProfessor();
    this.material = factory.criarMaterialDidatico();
    this.avaliacao = factory.criarAvaliacao();
}
```

Ao receber uma `EscolaPublicaFactory`, a sala recebe todos os elementos da escola pública.

Ao receber uma `EscolaPrivadaFactory`, a sala recebe todos os elementos da escola privada.

## Estrutura do padrão

| Papel no padrão | Classe no projeto |
|---|---|
| Abstract Factory | `EscolaFactory` |
| Concrete Factory | `EscolaPublicaFactory` |
| Concrete Factory | `EscolaPrivadaFactory` |
| Abstract Product | `Professor` |
| Abstract Product | `MaterialDidatico` |
| Abstract Product | `Avaliacao` |
| Concrete Product | `ProfessorEscolaPublica` |
| Concrete Product | `ProfessorEscolaPrivada` |
| Cliente | `SalaDeAula` |

## Diagrama simplificado

```mermaid
classDiagram
    class EscolaFactory {
        <<interface>>
        +criarProfessor()
        +criarMaterialDidatico()
        +criarAvaliacao()
    }

    class EscolaPublicaFactory
    class EscolaPrivadaFactory
    class Professor
    class MaterialDidatico
    class Avaliacao
    class SalaDeAula

    EscolaFactory <|.. EscolaPublicaFactory
    EscolaFactory <|.. EscolaPrivadaFactory

    SalaDeAula --> EscolaFactory
    EscolaFactory --> Professor
    EscolaFactory --> MaterialDidatico
    EscolaFactory --> Avaliacao
```

## Como executar

Requisitos:

- Java 17 ou superior
- Maven

Na pasta do projeto:

```bash
mvn compile
mvn exec:java
```

Também é possível executar a classe `Aplicacao.java` diretamente pela IDE.

## Exemplo de saída

```text
Escolha o tipo de escola:
1 - Escola pública
2 - Escola privada
Opção: 1

=== INÍCIO DA AULA ===
Professor da escola pública se apresenta à turma.
Ensino com foco no currículo da rede pública.
Livro didático e apostila fornecidos pela rede pública.
Avaliação bimestral padronizada da rede pública.
=== FIM DA AULA ===
```

## Exercício para os alunos

Acrescente uma terceira família chamada `EscolaTecnicaFactory`.

Ela deverá criar:

- `ProfessorEscolaTecnica`
- `MaterialEscolaTecnica`
- `AvaliacaoEscolaTecnica`

O objetivo é mostrar que uma nova família pode ser adicionada sem alterar a classe `SalaDeAula`.
