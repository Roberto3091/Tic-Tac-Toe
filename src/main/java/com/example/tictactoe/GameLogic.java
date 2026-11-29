package com.example.tictactoe;

public final class GameLogic {
    private GameLogic() {
    }

    public static char determineWinner(GameBoard board) {
        int[][] winPatterns = {
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},
                {0, 4, 8},
                {2, 4, 6}
        };

        for (int[] pattern : winPatterns) {
            char first = board.getCell(pattern[0]);
            if (first != ' ' && first == board.getCell(pattern[1]) && first == board.getCell(pattern[2])) {
                return first;
            }
        }

        return ' ';
    }

    public static boolean hasWinner(GameBoard board) {
        return determineWinner(board) != ' ';
    }
}
