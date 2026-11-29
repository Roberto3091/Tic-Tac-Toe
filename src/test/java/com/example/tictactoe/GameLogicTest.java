package com.example.tictactoe;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameLogicTest {
    @Test
    void detectsHorizontalWin() {
        GameBoard board = new GameBoard();
        board.placeMark(0, 'X');
        board.placeMark(1, 'X');
        board.placeMark(2, 'X');

        assertEquals('X', GameLogic.determineWinner(board));
        assertTrue(GameLogic.hasWinner(board));
    }

    @Test
    void detectsDiagonalWin() {
        GameBoard board = new GameBoard();
        board.placeMark(0, 'O');
        board.placeMark(4, 'O');
        board.placeMark(8, 'O');

        assertEquals('O', GameLogic.determineWinner(board));
        assertTrue(GameLogic.hasWinner(board));
    }

    @Test
    void noWinnerWhenBoardIsEmpty() {
        GameBoard board = new GameBoard();

        assertEquals(' ', GameLogic.determineWinner(board));
        assertFalse(GameLogic.hasWinner(board));
    }
}
