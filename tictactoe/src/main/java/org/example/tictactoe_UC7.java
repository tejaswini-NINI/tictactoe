import java.util.Random;

public class tictactoe_UC7 {

    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

    // UC7: Computer Makes a Random Move
    // Goal: Allow computer to make a random valid move
    // Actor: Computer Player
    // Flow: Generate random slot → Check validity → Place move

    public static void computerMove() {
        Random rand = new Random();
        int move;

        // Loop until valid move is found
        do {
            move = rand.nextInt(9); // Generate random slot (0–8)
        } while (board[move] != ' '); // Check if slot is empty

        // Place move
        board[move] = 'O';

        System.out.println("Computer placed 'O' at position: " + (move + 1));
    }

    // Display board
    public static void printBoard() {
        System.out.println();
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("UC7: Computer Random Move Demo");

        printBoard();
        computerMove();  // UC7 execution
        printBoard();
    }
}