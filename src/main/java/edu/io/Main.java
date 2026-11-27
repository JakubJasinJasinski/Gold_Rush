package edu.io;

public class Main {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        Game game = new Game();
        Player player = new Player();
        game.join(player);
        game.start();
    }
}
