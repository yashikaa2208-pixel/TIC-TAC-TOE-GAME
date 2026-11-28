import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }

        char player = 'X';
        boolean gameOver = false;

        Scanner scanner = new Scanner(System.in);

        while (!gameOver) {

            printBoard(board);

            System.out.println("Player " + player + " enter row and column (0-2): ");

            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // Check valid position
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position, try again.");
                continue;
            }

            if (board[row][col] == ' ') {

                board[row][col] = player;

                // Check winner
                gameOver = haveWon(board, player);

                if (gameOver) {
                    printBoard(board);
                    System.out.println("🎉 Congratulations! Player " + player + " is the WINNER! 🎉");
                } else if (isDraw(board)) {
                    printBoard(board);
                    System.out.println("Game Draw!");
                    gameOver = true;
                } else {
                    // Switch player
                    player = (player == 'X') ? 'O' : 'X';
                }

            } else {
                System.out.println("Invalid move, try again.");
            }
        }
        System.out.println("Thanks for playing Tic Tac Toe!");
        System.out.println("Game completed successfully!");
        scanner.close();
    }

    // Check winner
    public static boolean haveWon(char[][] board, char player) {

        // Check rows
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == player &&
                    board[row][1] == player &&
                    board[row][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == player &&
                    board[1][col] == player &&
                    board[2][col] == player) {
                return true;
            }
        }

        // Check diagonal
        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {
            return true;
        }

        // Check opposite diagonal
        if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {
            return true;
        }

        return false;
    }

    // Print board
    public static void printBoard(char[][] board) {

        System.out.println();

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                System.out.print(" " + board[row][col] + " ");

                if (col < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (row < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    // Check draw
    public static boolean isDraw(char[][] board) {

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

}
// Done