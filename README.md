# Herança e Generalização

Exercícios de herança, generalização e sobrescrita de métodos em Java.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Exercícios da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul). A pasta `Aula2309/` é o exemplo feito em aula no dia 23/09; as demais são da lista de exercícios (os números 1 e 6 não estão no repositório).

## Exercícios

| Pasta | Hierarquia | O que o `Main` faz |
|---|---|---|
| `Aula2309/` | `Pessoa` → `PessoaFisica` (CPF), `PessoaJuridica` (CNPJ) | Cria uma pessoa de cada tipo e imprime com `toString` sobrescrito |
| `2-Item/` | `Item` → `Livro`; `Item` → `Midia` → `CD`, `VHS` | Cria um livro, um CD e uma fita VHS e imprime os dados |
| `3-Simples/` | `Conta` → `ContaSimples` (poupança), `ContaEspecial` (limite e dias sem juros) | Cria as duas contas e chama `mostrarDados()`, sobrescrito em cada subclasse |
| `4-veiculo/` | `Veiculo` → `Carro` (portas), `Moto` (cilindradas), `Caminhao` (eixos) | Cria um de cada e imprime os atributos |
| `5-Animal/` | `Animal` → `Mamifero` → `Cao`, `Gato`; `Animal` → `Reptil` → `Lagarto`, `Tartaruga` | Cria quatro animais e mostra os dados de cada nível da hierarquia |
| `7-PessoaAlunoProfessor/` | `Pessoa` → `Aluno` (matrícula), `Professor` (disciplina) | Instancia um aluno e um professor |

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

```bash
cd 5-Animal
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No IntelliJ IDEA: **File > Open** na pasta do exercício, marque `src` como *Sources Root* se preciso e rode `Main`.

## Estrutura

```
<exercicio>/src/
├── Main.java
├── <Superclasse>.java
└── <Subclasses>.java
```

## Status e próximos passos

Concluído (exercícios de aula). Ideias:

- Marcar `Animal`, `Item`, `Veiculo` e `Conta` como `abstract` e usar `@Override` nos métodos sobrescritos
- Mostrar polimorfismo de verdade: guardar os objetos em uma `List<Animal>` e chamar `emitirSom()` em laço (hoje os métodos `emitirSom()`/`mover()` estão vazios)
- Encapsular os atributos (`private` + getters), que hoje são acessados direto no `Main` em `4-veiculo`

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
