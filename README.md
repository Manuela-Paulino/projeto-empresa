# Projeto Empresa

## 1. Descrição

Projeto de estudo desenvolvido em Java com o objetivo de praticar conceitos de orientação a objetos, modelagem de domínio, validações e testes unitários.

O projeto representa a modelagem de uma empresa, contemplando seus dados cadastrais, endereços, telefones e informações de auditoria.

## 2. Tecnologias utilizadas

- **Java 21:** linguagem de programação.
- **Maven:** gerenciamento de dependências e estrutura do projeto.
- **JUnit 5:** criação e execução dos testes unitários.
- **Hamcrest:** utilização de matchers para verificações nos testes.

## 3. Estrutura do projeto

O projeto está organizado em três pacotes principais:

### constantes
Contém as classes responsáveis por centralizar mensagens de validação, padrões e valores constantes utilizados no projeto.

### model
Contém as classes que representam os elementos da modelagem:

- `Empresa`
- `Endereco`
- `Telefone`
- `Auditoria`

### util
Contém as classes utilitárias responsáveis por validações e operações auxiliares, como validação de CNPJ, CEP e campos obrigatórios.

## 4. Principais conceitos aplicados

- Encapsulamento por meio de atributos privados, getters e setters.
- Validação de campos obrigatórios.
- Validação de valores não negativos.
- Validação e normalização de CNPJ.
- Validação de CEP utilizando expressões regulares.
- Utilização de `List` e `Set` para representar coleções.
- Implementação dos métodos `toString()`, `equals()` e `hashCode()`.
- Utilização de constantes para centralizar mensagens e valores fixos.
- Separação de responsabilidades entre classes de modelo e classes utilitárias.

## 5. Testes unitários

Os testes foram desenvolvidos utilizando JUnit 5 e Hamcrest.

São contemplados cenários de sucesso e de falha, incluindo valores válidos, inválidos, nulos, vazios e em branco, além de verificações de igualdade, coleções e métodos das classes de modelagem.

A classe `TestRunner` permite executar os testes do projeto em conjunto.

## 6. Como executar os testes

Pelo Spring Tool Suite (STS) ou Eclipse:

1. Localize a classe `TestRunner` no pacote `br.com.contmatic.prova`, dentro de `src/test/java`.
2. Clique com o botão direito sobre a classe.
3. Selecione **Run As → JUnit Test**.

Os resultados da execução serão apresentados na aba JUnit da IDE.