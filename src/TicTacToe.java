import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;

    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String playAgain;

        do {
            clearBoard();
            String currentPlayer = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();
                System.out.println("Player " + currentPlayer + ", enter your move (row and column 1–3):");

                int row = input.nextInt();
                int col = input.nextInt();

                // convert to array indices
                row--;
                col--;

                // validate move
                while (!isValidMove(row, col)) {
                    System.out.println("Invalid move! Try again.");
                    System.out.print("Enter row and column 1–3: ");
                    row = input.nextInt() - 1;
                    col = input.nextInt() - 1;
                }

                // apply move
                board[row][col] = currentPlayer;
                moveCount++;

                // check win (only possible after move 5)
                if (moveCount >= 5) {
                    if (isWin(currentPlayer)) {
                        display();
                        System.out.println("Player " + currentPlayer + " WINS!");
                        gameOver = true;
                        break;
                    }
                }

                // check tie
                if (moveCount == 9 || isTie()) {
                    display();
                    System.out.println("The game is a TIE!");
                    gameOver = true;
                    break;
                }

                // toggle players
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }

            System.out.print("Play again? (y/n): ");
            playAgain = input.next();

        } while (playAgain.equalsIgnoreCase("y"));
    }

    // -------------------------------------------------
    // Helper Methods
    // -------------------------------------------------

    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\n   1   2   3");
        for (int r = 0; r < ROWS; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c]);
                if (c < COLS - 1) System.out.print(" |");
            }
            System.out.println();
            if (r < ROWS - 1) System.out.println("  ---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return row >= 0 && col >= 0 &&
                row < ROWS && col < COLS &&
                board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return (isRowWin(player) || isColWin(player) || isDiagonalWin(player));
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) ||

                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie() {
        // full board = tie
        boolean full = true;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) {
                    full = false;
                }
            }
        }
        if (full) return true;

        // otherwise check if ALL win lines are blocked
        String[] players = {"X", "O"};

        // 8 win vectors
        int[][][] wins = {
                { {0,0},{0,1},{0,2} }, // row 0
                { {1,0},{1,1},{1,2} }, // row 1
                { {2,0},{2,1},{2,2} }, // row 2
                { {0,0},{1,0},{2,0} }, // col 0
                { {0,1},{1,1},{2,1} }, // col 1
                { {0,2},{1,2},{2,2} }, // col 2
                { {0,0},{1,1},{2,2} }, // diag
                { {0,2},{1,1},{2,0} }  // diag
        };

        for (int[][] line : wins) {
            boolean hasX = false;
            boolean hasO = false;

            for (int[] pos : line) {
                String val = board[pos[0]][pos[1]];
                if (val.equals("X")) hasX = true;
                if (val.equals("O")) hasO = true;
            }

            // If any win line is NOT blocked, no tie yet
            if (!(hasX && hasO)) {
                return false;
            }
        }

        return true;
    }
}
