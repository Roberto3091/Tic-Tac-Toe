
package com.example.tictactoe;

public class GameBoard {
    private final char[] cells;

    public GameBoard() {
        this.cells = new char[9];
        for (int i = 0; i < cells.length; i++) {
            cells[i] = ' ';
        }
    }

    public boolean isCellEmpty(int position) {
        validatePosition(position);
        return cells[position] == ' ';
    }

    public void placeMark(int position, char mark) {
        validatePosition(position);

        if (mark != 'X' && mark != 'O') {
            throw new IllegalArgumentException("Mark must be X or O.");
        }

        if (!isCellEmpty(position)) {
            throw new IllegalArgumentException("Cell is already occupied.");
        }

        cells[position] = mark;
    }

    public boolean isFull() {
        for (char cell : cells) {
            if (cell == ' ') {
                return false;
            }
        }
        return true;
    }

    public char getCell(int position) {
        validatePosition(position);
        return cells[position];
    }

    public void printBoard() {
        System.out.println();

        for (int row = 0; row < 3; row++) {
            int start = row * 3;

            for (int col = 0; col < 3; col++) {
                int position = start + col;

                char display = cells[position] == ' '
                        ? (char) ('1' + position)
                        : cells[position];

                System.out.print(" " + display + " ");

                if (col < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (row < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    public void reset() {
        for (int i = 0; i < cells.length; i++) {
            cells[i] = ' ';
        }
    }

    private void validatePosition(int position) {
        if (position < 0 || position >= cells.length) {
            throw new IllegalArgumentException(
                    "Position must be between 1 and 9."
            );
        }
    }
}
