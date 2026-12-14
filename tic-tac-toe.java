import java.util.Scanner;

public class TicTacToe {
    private static char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int moves = 0;

        System.out.println("Welcome to Tic-Tac-Toe! Choose a position (1-9) to make your move.");

        while (moves < 9) {
            printBoard();
            System.out.print("Player " + currentPlayer + ", enter your move (1-9): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number between 1 and 9.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt() - 1;

            if (choice < 0 || choice > 8 || board[choice] == 'X' || board[choice] == 'O') {
                System.out.println("Invalid move. That spot is either taken or out of range. Try again.");
                continue;
            }

            board[choice] = currentPlayer;
            moves++;

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                scanner.close();
                return;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        printBoard();
        System.out.println("It's a tie!");
        scanner.close();
    }

    private static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i * 3] + " | " + board[i * 3 + 1] + " | " + board[i * 3 + 2]);
            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
        System.out.println();
    }

    private static boolean checkWinner(char player) {
        int[][] winConditions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6}             // Diagonals
        };

        for (int[] condition : winConditions) {
            if (board[condition[0]] == player &&
                board[condition[1]] == player &&
                board[condition[2]] == player) {
                return true;
            }
        }
        return false;
    }
}
