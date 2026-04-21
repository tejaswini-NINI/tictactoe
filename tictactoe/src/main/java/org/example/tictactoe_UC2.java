import java.util.Random;

public class tictactoe_UC2{

    // Game state variables
    static char userSymbol;
    static char computerSymbol;
    static boolean userTurn;

    // Function to perform toss
    public static void toss() {

        Random random = new Random();   // Correct object creation
        int tossResult = random.nextInt(2); // 0 or 1

        if (tossResult == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            userTurn = true;

            System.out.println("User won the toss!");
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            userTurn = false;

            System.out.println("Computer won the toss!");
        }

        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);

        if (userTurn) {
            System.out.println("User will play first.");
        } else {
            System.out.println("Computer will play first.");
        }
    }

    public static void main(String[] args) {
        toss();
    }
}