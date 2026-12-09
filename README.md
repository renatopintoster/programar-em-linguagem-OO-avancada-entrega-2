# Biblioteca de Jogos — Fila Circular em Java

Projeto referente à primeira entrega da disciplina **Programar em Linguagem Orientada à Objeto Avançada**, do curso superior de Análise e Desenvolvimento de Sistemas.

Equipe:
Renato Pinto Cavalcanti, matrícula: 2615050032

## Resumo

Aplicação de console em Java que simula uma biblioteca de jogos de um usuário utilizando a estrutura de dados **Fila Circular** implementada sobre um vetor (`array`), sem uso de coleções prontas da linguagem para o armazenamento.

A biblioteca inicia com capacidade para 10 jogos (5 já cadastrados inicialmente) e oferece um menu interativo para:

1. **Adicionar jogo** (inserção no fim da fila, com verificação de duplicidade e capacidade);
2. **Remover jogo pelo nome** (remoção preservando a ordem circular dos demais itens);
3. **Buscar jogo pelo nome** (recuperação do objeto a partir de um atributo);
4. **Listar todos os jogos** (do início ao fim da fila);
5. **Contar jogos** (quantidade atual e capacidade total);
6. **Consultar posição de um jogo** (exibindo também o jogo que está à frente e o que vem após).
## Estrutura do Projeto

```text
src/
├── application/
│   └── BibliotecaJogos.java   # Classe principal com o menu interativo
└── entities/
    ├── FilaCircular.java      # Implementação da Fila Circular de jogos
    └── Jogo.java              # Classe que representa o item Jogo
```

## Como Compilar e Executar

A partir da pasta raiz do projeto:

```powershell
javac -encoding UTF-8 -d out src\entities\*.java src\application\*.java
java -cp out application.BibliotecaJogos
```
