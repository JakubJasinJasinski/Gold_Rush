package edu.io;

import edu.io.token.EmptyToken;
import edu.io.token.Token;
import java.util.Random;

public class Board {
    private static final int DEFAULT_SIZE = 8;
    private final Token[][] grid;
    private final Random random = new Random();

    public record Coords(int col, int row) { }

    public Board() {
        this(DEFAULT_SIZE);
    }

    public Board(int size) {
        if (size <= 0) throw new IllegalArgumentException("Board size must be positive");
        grid = new Token[size][size];
        clean();
    }

    public int size() {
        return grid.length;
    }

    public boolean isInside(int col, int row) {
        return col >= 0 && row >= 0 && col < size() && row < size();
    }

    public void placeToken(int col, int row, Token token) {
        if (!isInside(col, row)) throw new IllegalArgumentException("Position outside board");
        if (token == null) throw new IllegalArgumentException("Token cannot be null");
        grid[col][row] = token;
    }

    public Token peekToken(int col, int row) {
        if (!isInside(col, row)) throw new IllegalArgumentException("Position outside board");
        return grid[col][row];
    }

    public void clean() {
        for (int col = 0; col < size(); col++) {
            for (int row = 0; row < size(); row++) {
                grid[col][row] = new EmptyToken();
            }
        }
    }

    public Coords placeForPlayer() {
        // Losuj puste pole, aby pionek nie pojawiał się na innym żetonie.
        for (int attempt = 0; attempt < size() * size() * 2; attempt++) {
            int col = size() > 2 ? 1 + random.nextInt(size() - 2) : random.nextInt(size());
            int row = size() > 2 ? 1 + random.nextInt(size() - 2) : random.nextInt(size());
            if (grid[col][row] instanceof EmptyToken) return new Coords(col, row);
        }
        // Gdy plansza jest pełna, zgłoś brak miejsca.
        throw new IllegalStateException("No empty position available on board");
    }

    public void display() {
        for (int row = 0; row < size(); row++) {
            for (int col = 0; col < size(); col++) {
                System.out.print(grid[col][row].label() + " ");
            }
            System.out.println();
        }
    }
}
