#  Sudoku em Java

Este projeto é um desafio prático, no qual o objetivo é implementar um jogo de Sudoku aplicando conceitos de POO.

---

##   Funcionalidades

- Iniciar um novo jogo

- Inserir números no tabuleiro
- Remover números
- Visualizar o tabuleiro
- Checar se o jogo está completo
- Resetar os números adicionados pelo jogador
- Finalizar jogo

---
## 🔗 Diagrama da Arquitetura

```mermaid
classDiagram
    class SudokuGame {
        +main(String[] args)
    }

    class Board {
        -int[][] grid
        +getGrid()
        +setNumber(row, col, num)
        +removeNumber(row, col)
    }

    class GameService {
        -Board board
        +startGame()
        +clearUserNumbers()
        +finalizeGame()
        +getBoard()
    }

    class Menu {
        -GameService service
        -Scanner sc
        +show()
        +placeNumber()
        +removeNumber()
        +printBoard()
        +checkStatus()
    }

    SudokuGame --> Board
    SudokuGame --> GameService
    SudokuGame --> Menu
    GameService --> Board
    Menu --> GameService





