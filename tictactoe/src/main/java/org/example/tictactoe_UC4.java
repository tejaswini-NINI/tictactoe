public class tictactoe_UC4 {

    // Method to convert slot to row and column
    public static int[] getBoardPosition(int slot) {
        int index = slot - 1; // Convert to 0-based index

        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col}; // Return as array
    }

    public static void main(String[] args) {
        int slot = 5; // Example input

        int[] position = getBoardPosition(slot);

        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}