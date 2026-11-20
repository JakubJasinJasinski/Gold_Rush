package edu.io;

public class Board {
    public final int size;
    private final Token[][] board;
    private final String EMPTY_TOKEN_LABEL = "・";

    public Board() {
        this.size = 8;
        this.board = new Token[size][size];
        clean();
    }

    public void placeToken(int row, int col, Token token) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IndexOutOfBoundsException("Pozycja poza planszą.");
        }
        board[row][col] = token;
    }

    public Token peekToken(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IndexOutOfBoundsException("Pozycja poza planszą.");
        }
        return board[row][col];
    }

    public void clean() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                board[row][col] = new Token(EMPTY_TOKEN_LABEL);
            }
        }
    }

    public void display() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                System.out.print(board[row][col].label + " ");
            }
            System.out.println();
        }
    }
}
