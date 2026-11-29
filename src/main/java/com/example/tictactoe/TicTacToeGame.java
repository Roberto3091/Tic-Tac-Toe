package com.example.tictactoe;

import java.util.Scanner;

public class TicTacToeGame {
    private final GameBoard board;
    private final Scanner scanner;
    private char currentPlayer;

    public TicTacToeGame() {
        this.board = new GameBoard();
        this.scanner = new Scanner(System.in);
        this.currentPlayer = 'X';
    }

    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame();
        game.play();
    }

    public void play() {
        while (true) {
            board.printBoard();
            System.out.println("Player " + currentPlayer + ", choose a cell (0-8):");
            int move = readMove();

            try {
                board.placeMark(move, currentPlayer);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move: " + e.getMessage());
                continue;
            }

            if (GameLogic.hasWinner(board)) {
                board.printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (board.isFull()) {
                board.printBoard();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        System.out.println("Game over. Thanks for playing!");
    }

    private int readMove() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int position = Integer.parseInt(input);
                if (position < 0 || position > 8) {
                    throw new NumberFormatException();
                }
                return position;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number from 0 to 8.");
            }
        }
    }
}
