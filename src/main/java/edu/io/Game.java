package edu.io;

import edu.io.token.GoldToken;
import edu.io.token.PlayerToken;
import java.util.Scanner;

public class Game {
    private final Board board = new Board();
    private PlayerToken playerToken;

    public void join(Player player) {
        if (player == null) throw new IllegalArgumentException("Player cannot be null");
        PlayerToken token = new PlayerToken(board);
        player.assignToken(token);
        playerToken = token;
    }

    public void start() {
        if (playerToken == null) {
            throw new IllegalStateException("A player must join before the game starts");
        }
        // Złoto jest rozmieszczane losowo; na tym etapie nie można go jeszcze zbierać.
        for (int i = 0; i < 3; i++) {
            Board.Coords position = board.placeForPlayer();
            board.placeToken(position.col(), position.row(), new GoldToken());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Gold Rush - sterowanie: W/A/S/D, Q = koniec");
        while (true) {
            board.display();
            System.out.print("Ruch: ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) break;
            if (input.isEmpty()) continue;
            PlayerToken.Move move = switch (input.charAt(0)) {
                case 'A' -> PlayerToken.Move.LEFT;
                case 'D' -> PlayerToken.Move.RIGHT;
                case 'W' -> PlayerToken.Move.UP;
                case 'S' -> PlayerToken.Move.DOWN;
                default -> null;
            };
            if (move == null) {
                System.out.println("Nieznany ruch. Użyj W/A/S/D albo Q.");
                continue;
            }
            try {
                playerToken.move(move);
            } catch (IllegalArgumentException e) {
                System.out.println("Nie można wyjść poza planszę.");
            }
        }
    }
}
