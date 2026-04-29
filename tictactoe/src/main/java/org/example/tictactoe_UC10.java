package org.example;

public class tictactoe_UC10 {

    // Function to detect draw condition
    static boolean isBoardFull(char[][] board) {

        // Loop traversal of entire board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                // Check for empty cell
                if (board[i][j] == ' ') {
                    return false; // Move still possible
                }
            }
        }

        return true; // No empty cells → draw condition
    }

    public static void main(String[] args) {

        char[][] board = {
                {'X', 'O', 'X'},
                {'O', 'X', 'O'},
                {'O', 'X', 'O'}
        };

        if (isBoardFull(board)) {
            System.out.println("Board is full. Draw!");
        } else {
            System.out.println("Moves still possible.");
        }
    }
}

