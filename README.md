# Teste Pratico Java - Iniflex

Projeto Java desenvolvido para resolver o teste prático da Projedata com foco em orientação a objetos, `LocalDate`, `BigDecimal`, coleções e streams.

## Estrutura

- `src/Pessoa.java`: classe base com nome e data de nascimento.
- `src/Funcionario.java`: herda de `Pessoa` e adiciona salario e funcao.
- `src/Principal.java`: executa todos os requisitos do enunciado.

## Requisitos implementados

- cadastro dos funcionarios na ordem da tabela;
- remocao do funcionario Joao;
- impressao formatada de datas e valores;
- reajuste salarial de 10%;
- agrupamento por funcao;
- impressao dos agrupamentos;
- filtro de aniversariantes dos meses 10 e 12;
- identificacao do funcionario mais velho;
- ordenacao alfabetica;
- soma total dos salarios;
- calculo de salarios minimos por funcionario.

## Como executar

```bash
javac -d out src/*.java
java -cp out Principal
```

## Java utilizado

- Java 23
