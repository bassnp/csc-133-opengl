// Jaden Bruha, CSC133 - 09, Assignment #1

package mechanicsBE;

import java.util.Arrays;
import java.util.Scanner;

public class slTTTBoard {
    boolean kill_switch = false;

    // For formatting chosen cells
    char[] chars = {'_', 'P', 'P'};
    // Board for cells to be chosen where each cell can hold 1 of 3 states as an int; 0-neither, 1-player1, 2-player2
    int[][] board = new int[3][3];

    Scanner scanner;
    // Constructor:
    public slTTTBoard() {
        scanner = new Scanner(System.in);
        // Initialize the board with all zeros
        resetBoard();
    }
    
    // Private:
    private void resetBoard() {
        for (int[] col : board) // Get a row, fill its column
            Arrays.fill(col, 0);
    }

    private void promptNextMove(int player) {
        boolean validMove = false;
        while (!validMove) {
            System.out.print("Player #" + player + ", enter a valid cell with the format 'row column' (starting from zero): ");
            String move = scanner.nextLine().trim();

            // Quick-quit kill-switch
            if(move.equalsIgnoreCase("q")) {
                kill_switch = true;
                System.out.println("Good bye - come again!");
                break;
            }

            if (move.length() == 3) { // Format check
                char dig_1 = move.charAt(0);
                char dig_2 = move.charAt(2);
                if (Character.isDigit(dig_1) && Character.isDigit(dig_2)) { // Format check
                    int row_val = Character.getNumericValue(dig_1);
                    int col_val = Character.getNumericValue(dig_2);
                    if (row_val >= 0 && row_val <= 2 && col_val >= 0 && col_val <= 2) { // Validate bounds
                        if (board[row_val][col_val] == 0) { // Empty cell
                            board[row_val][col_val] = player;
                            validMove = true;
                        } else
                            System.out.print("That cell is already taken.");
                    } else
                        System.out.print("Specified cell coordinates are out of bounds.");
                } else
                    System.out.print("Invalid digits.");
            } else
                System.out.print("Invalid input size.");

            if(!validMove)
                System.out.println(" Please try again.");
        }
    }

    private boolean promptAgain() {
        System.out.println("\nWould you like to play again?");
        while (true) {
            // Prompt play again
            System.out.println("Please enter 'y' for yes or 'n' for no:");
            String response = scanner.nextLine().trim().toLowerCase();

            // Check response
            if (response.equals("y") || response.equals("n"))
                return response.equals("y");
            else
                System.out.println("Invalid input.");
        }
    }

    // Public:
    public void printBoard() {
        for (int[] rows : board) { // Rows \/
            for (int column_v : rows) // Columns <>
                System.out.print(chars[column_v] + " ");
            System.out.println();
        }
    }

    public void play() {
        int turn = 0;

        // Mainloop
        while (true) {
            turn++;
            int player = turn % 2 == 0 ? 2 : 1;
            promptNextMove(player);

            if (kill_switch) // 'q' for kill switch
                break;

            printBoard();

            //END Board is full and no-one won
            if (turn == 9) {
                System.out.println("Game Over!");
                if (!promptAgain()) {
                    scanner.close();
                    break;
                } else {
                    turn = 0;
                    resetBoard();
                    printBoard();
                }
            }
        }
    }
}