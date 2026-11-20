package edu.io;

public class Main {
    public static void main(String[] args) {
        System.out.println("Gold Rush");

        Board board = new Board();
        Token gold = new Token("💰︎");
        Token player = new Token("웃");

        board.placeToken(3, 2, player);
        board.placeToken(4, 5, gold);

        System.out.println("Board:");
        board.display();

        System.out.println("\nChecking field:");
        Token found = board.peekToken(3, 2);
        System.out.println("Found: " + found.label);

        System.out.println("\nCleaning board:");
        board.clean();
        board.display();
    }
}
