package ui;

import model.Board;
import service.GameService;

import java.util.Scanner;

public class Menu {
    private GameService service;
    private Scanner sc = new Scanner(System.in);

    public Menu(GameService service) {
        this.service = service;
    }

    public void show() {
        Board board = service.getBoard();
        int choice;

        while (true) {
            System.out.println("\n===== Sudoku Menu =====");
            System.out.println("1. Iniciar um novo jogo");
            System.out.println("2. Colocar um novo número");
            System.out.println("3. Remover um número");
            System.out.println("4. Verificar jogo");
            System.out.println("5. Verificar status do jogo");
            System.out.println("6. Limpar números do jogador");
            System.out.println("7. Finalizar o jogo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    board.startGame();
                    printBoard();
                }
                case 2 -> placeNumber();
                case 3 -> removeNumber();
                case 4 -> printBoard();
                case 5 -> checkStatus();
                case 6 -> service.clearUserNumbers();
                case 7 -> {
                    if (service.finalizeGame()) return;
                }
                case 0 -> {
                    System.out.println("Saindo do jogo.");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void printBoard() {
        int[][] b = service.getBoard().getBoard();
        System.out.println("\nTabuleiro Atual:");
        for (int i = 0; i < Board.SIZE; i++) {
            if (i % 3 == 0 && i != 0) System.out.println("------+-------+------");
            for (int j = 0; j < Board.SIZE; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(b[i][j] == 0 ? ". " : b[i][j] + " ");
            }
            System.out.println();
        }
    }

    private void placeNumber() {
        System.out.print("Digite o número a colocar (1-9): ");
        int num = sc.nextInt();
        System.out.print("Digite a linha (0-8): ");
        int row = sc.nextInt();
        System.out.print("Digite a coluna (0-8): ");
        int col = sc.nextInt();

        if (row < 0 || row >= Board.SIZE || col < 0 || col >= Board.SIZE || num < 1 || num > 9) {
            System.out.println("Entrada inválida!");
            return;
        }

        service.placeNumber(row, col, num);
    }

    private void removeNumber() {
        System.out.print("Digite a linha (0-8) do número a remover: ");
        int row = sc.nextInt();
        System.out.print("Digite a coluna (0-8) do número a remover: ");
        int col = sc.nextInt();

        if (row < 0 || row >= Board.SIZE || col < 0 || col >= Board.SIZE) {
            System.out.println("Entrada inválida!");
            return;
        }

        service.removeNumber(row, col);
    }

    private void checkStatus() {
        Board board = service.getBoard();
        if (!board.isGameStarted()) {
            System.out.println("Status: Não iniciado, Sem erros");
            return;
        }

        boolean complete = board.isComplete();
        boolean hasError = board.hasErrors();

        if (complete && !hasError) System.out.println("Status: Completo, Sem erros");
        else if (complete) System.out.println("Status: Completo, Com erros");
        else if (hasError) System.out.println("Status: Incompleto, Com erros");
        else System.out.println("Status: Incompleto, Sem erros");
    }
}
