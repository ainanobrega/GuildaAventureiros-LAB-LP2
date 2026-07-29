# Sistema de Guilda de Aventureiros

Laboratorio desenvolvido para a disciplina de Laboratorio de Programação 2 da faculdade.

Sistema em Java que simula o gerenciamento de uma guilda de aventureiros (Guerreiro, Mago e Arqueiro), incluindo cadastro de aventureiros e controle de missões por nível de dificuldade.

## Estrutura do projeto

```
src/
├── model/         # Classes de domínio (Aventureiro, Guerreiro, Mago, Arqueiro, DificuldadeMissao, SistemaGuilda)
├── Controlador/    # Regras de negócio (ControladorGuilda)
├── Console/         # Interface via console (ConsoleGuilda)
├── Main/            # Ponto de entrada da aplicação (Main)
└── teste/           # Testes unitários (JUnit)
```

## Como executar

Compile todas as classes e rode a `Main`:

```bash
javac -d bin $(find src -name "*.java")
java -cp bin Main.Main
```

## Tecnologias

- Java
- JUnit (testes)
