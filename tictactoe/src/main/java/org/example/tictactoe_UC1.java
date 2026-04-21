package org.example;

public class tictactoe_UC1 {

    // Function to initialize the board
    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Function to display the board
    public static void displayBoard(char[][] board) {
        System.out.println("Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Move to next row
        }
    }

    public static void main(String[] args) {
        char[][] board = new char[3][3]; // Create 3x3 board

        initializeBoard(board); // Initialize with '-'
        displayBoard(board);    // Print the board
    }
}


