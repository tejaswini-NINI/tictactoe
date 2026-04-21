import java.util.Random;
import java.util.Scanner;

public class tictactoe_UC8 {

    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
    static char currentPlayer = 'X'; // Player starts

    // UC8: Continuous Turn-Based Game Loop
    // Goal: Continue gameplay until win or draw
    // Actor: Game System
    // Flow: Start → Player move → Check → Switch → Repeat

    // Print board
    public static void printBoard() {
        System.out.println();
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    // Check valid move
    public static boolean isValid(int pos) {
        return board[pos] == ' ';
    }

    // Player move
    public static void playerMove() {
        Scanner sc = new Scanner(System.in);
        int move;

        while (true) {
            System.out.print("Enter position (1-9): ");
            move = sc.nextInt() - 1;

            if (move >= 0 && move < 9 && isValid(move)) {
                board[move] = 'X';
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    // Computer move (random)
    public static void computerMove() {
        Random rand = new Random();
        int move;

        do {
            move = rand.nextInt(9);
        } while (!isValid(move));

        board[move] = 'O';
        System.out.println("Computer placed O at position: " + (move + 1));
    }

    // Check win
    public static boolean checkWin(char p) {
        return (board[0]==p && board[1]==p && board[2]==p) ||
                (board[3]==p && board[4]==p && board[5]==p) ||
                (board[6]==p && board[7]==p && board[8]==p) ||
                (board[0]==p && board[3]==p && board[6]==p) ||
                (board[1]==p && board[4]==p && board[7]==p) ||
                (board[2]==p && board[5]==p && board[8]==p) ||
                (board[0]==p && board[4]==p && board[8]==p) ||
                (board[2]==p && board[4]==p && board[6]==p);
    }

    // Check draw
    public static boolean isDraw() {
        for (char c : board) {
            if (c == ' ') return false;
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println("UC8: Continuous Turn-Based Game Loop");

        while (true) {
            printBoard();

            if (currentPlayer == 'X') {
                playerMove();
            } else {
                computerMove();
            }

            // Check win
            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            // Check draw
            if (isDraw()) {
                printBoard();
                System.out.println("Game is a Draw!");
                break;
            }

            // Switch turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }
}