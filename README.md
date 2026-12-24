# Sistema de Biblioteca Simples

Mini-projecto em Java para praticar Programação Orientada a Objectos (POO).

> **Estado:** em desenvolvimento.

## Funcionalidades previstas

- Adicionar livros e registar usuários (alunos e professores)
- Emprestar e devolver livros
- Pesquisar livros por título ou autor
- Listar empréstimos atrasados
- Calcular multas por atraso

## Regras de negócio

| Tipo de usuário | Limite de livros | Prazo | Multa por dia de atraso |
|---|---|---|---|
| Aluno | 3 | 7 dias | 100 Kz |
| Professor | 5 | 15 dias | 50 Kz |

## Estrutura do projecto

```
biblioteca
├── app          → Main
├── modelo       → Livro, Usuario, Aluno, Professor, Emprestimo, EstadoEmprestimo
├── interfaces   → Emprestavel, Pesquisavel
├── servico      → Biblioteca
└── excecoes     → LivroIndisponivelException, LimiteExcedidoException, NaoEncontradoException
```

## Arquitectura

```mermaid
classDiagram
    class Emprestavel { <<interface>> }
    class Pesquisavel { <<interface>> }
    class Usuario { <<abstract>> }

    Emprestavel <|.. Livro
    Pesquisavel <|.. Livro
    Pesquisavel <|.. Usuario
    Usuario <|-- Aluno
    Usuario <|-- Professor
    Emprestimo --> Livro
    Emprestimo --> Usuario
    Biblioteca o-- Livro
    Biblioteca o-- Usuario
    Biblioteca o-- Emprestimo
```

## Conceitos de POO aplicados

| Conceito | Onde |
|---|---|
| Classes e objectos | `Livro`, `Usuario`, `Emprestimo`, `Biblioteca` |
| Herança | `Aluno` e `Professor` herdam de `Usuario` |
| Abstracção | `Usuario` é uma classe abstracta |
| Encapsulamento | Atributos privados, acedidos por métodos |
| Interfaces | `Emprestavel` e `Pesquisavel` |
| `static` | Contadores de identificadores e constantes |
| `final` | Identificadores, constantes e a classe `Emprestimo` |
| Polimorfismo | Limite, prazo e multa variam conforme o tipo de usuário |

## Como executar

1. Clonar o repositório.
2. Abrir a pasta no IntelliJ IDEA com um JDK (kit de desenvolvimento Java) instalado.
3. Executar a classe `Main`, no pacote `app`.

## Autor

Daniel, estudante de Engenharia Informática.