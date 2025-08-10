import java.util.Scanner;

public class TicTacToe {

    // Class-level constants and variables
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];
    private static Scanner console = new Scanner(System.in);

    public static void main(String[] args) {
        // Main game loop
        boolean playAgain = true;

        while (playAgain) {
            clearBoard();
            String currentPlayer = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();
                System.out.println("Player " + currentPlayer + "'s turn.");

                // Get valid move coordinates (1-3) and convert to zero-based
                int row = SafeInput.getRangedInt(console, "Enter row (1-3): ", 1, 3) - 1;
                int col = SafeInput.getRangedInt(console, "Enter column (1-3): ", 1, 3) - 1;

                // Loop until the move is valid
                while (!isValidMove(row, col)) {
                    System.out.println("Invalid move! That cell is already occupied or out of bounds.");
                    row = SafeInput.getRangedInt(console, "Enter row (1-3): ", 1, 3) - 1;
                    col = SafeInput.getRangedInt(console, "Enter column (1-3): ", 1, 3) - 1;
                }

                // Record the move
                board[row][col] = currentPlayer;
                moveCount++;

                // Check for win or tie if applicable
                if (moveCount >= 5 && isWin(currentPlayer)) {
                    display();
                    System.out.println("Player " + currentPlayer + " wins! Congratulations!");
                    gameOver = true;
                } else if (moveCount == 9 || isTie()) {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                } else {
                    // Toggle player
                    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
                }
            }

            // Ask if players want to play again
            playAgain = SafeInput.getYNConfirm(console, "Play again?");
        }

        System.out.println("Thanks for playing Tic Tac Toe!");
    }

    // Helper Methods

    /**
     * clearBoard()
     * Sets all elements of the board array to a blank space
     */
    private static void clearBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = " ";
            }
        }
    }

    /**
     * display()
     * Displays the current Tic Tac Toe board to the console
     */
    private static void display() {
        System.out.println();
        for (int i = 0; i < ROWS; i++) {
            System.out.print(" ");
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j]);
                if (j < COLS - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < ROWS - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    /**
     * isValidMove(int row, int col)
     * Checks if the move at the given coordinates is valid (within bounds and empty)
     */
    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS && board[row][col].equals(" ");
    }

    /**
     * isWin(String player)
     * Returns true if the specified player has won by any win condition
     */
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    /**
     * isRowWin(String player)
     * Returns true if the player has a complete row
     */
    private static boolean isRowWin(String player) {
        for (int i = 0; i < ROWS; i++) {
            boolean win = true;
            for (int j = 0; j < COLS; j++) {
                if (!board[i][j].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    /**
     * isColWin(String player)
     * Returns true if the player has a complete column
     */
    private static boolean isColWin(String player) {
        for (int j = 0; j < COLS; j++) {
            boolean win = true;
            for (int i = 0; i < ROWS; i++) {
                if (!board[i][j].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    /**
     * isDiagonalWin(String player)
     * Returns true if the player has a complete diagonal
     */
    private static boolean isDiagonalWin(String player) {
        boolean win1 = true; // Top-left to bottom-right
        boolean win2 = true; // Top-right to bottom-left

        for (int i = 0; i < ROWS; i++) {
            if (!board[i][i].equals(player)) {
                win1 = false;
            }
            if (!board[i][ROWS - 1 - i].equals(player)) {
                win2 = false;
            }
        }
        return win1 || win2;
    }

    /**
     * isTie()
     * Returns true if the game is tied (board full and no winner)
     */
    private static boolean isTie() {
        // If any space is empty, no tie yet
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (board[i][j].equals(" ")) {
                    return false;
                }
            }
        }
        // No winner and board full means tie
        return !isWin("X") && !isWin("O");
    }
}
