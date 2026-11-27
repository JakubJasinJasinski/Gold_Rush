package edu.io.token;

import edu.io.Board;

public class PlayerToken extends Token {
    public enum Move { NONE, LEFT, RIGHT, UP, DOWN }

    private final Board board;
    private int col;
    private int row;

    public PlayerToken(Board board) {
        this(board, board.placeForPlayer());
    }

    private PlayerToken(Board board, Board.Coords coords) {
        this(board, coords.col(), coords.row());
    }

    public PlayerToken(Board board, int col, int row) {
        super(Label.PLAYER_TOKEN_LABEL);
        if (board == null) throw new IllegalArgumentException("Board cannot be null");
        if (!board.isInside(col, row)) throw new IllegalArgumentException("Position outside board");
        this.board = board;
        this.col = col;
        this.row = row;
        board.placeToken(col, row, this);
    }

    public void move(Move dir) {
        int nextCol = col;
        int nextRow = row;
        switch (dir) {
            case LEFT -> nextCol--;
            case RIGHT -> nextCol++;
            case UP -> nextRow--;
            case DOWN -> nextRow++;
            case NONE -> { }
        }
        if (!board.isInside(nextCol, nextRow)) {
            throw new IllegalArgumentException("Cannot move outside the board");
        }
        board.placeToken(col, row, new EmptyToken());
        col = nextCol;
        row = nextRow;
        board.placeToken(col, row, this);
    }

    public Board.Coords pos() {
        return new Board.Coords(col, row);
    }
}
