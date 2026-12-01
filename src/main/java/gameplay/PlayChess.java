package gameplay;

import board.Board;

import java.util.List;
import java.util.Scanner;

public class PlayChess {
    public Board gameBoard;

    public PlayChess(Board board) {
        this.gameBoard = board;
    }

    // we will have move recording logic and update logic in here
    public void play() {
        while (true) {
            if (gameBoard.isGameOver()) {
                break;
            }
            List<String> currentMove = selectMove();
            gameBoard.move(currentMove.get(0), currentMove.get(1));
        }

        System.out.print("Game Over!");
        int winner = gameBoard.getGameOver();
        if (winner == 1) {
            System.out.print("White won!");
        } else if (winner == 2) {
            System.out.print("Black won!");
        } else {
            System.out.print("Stalemate!");
        }
    }

    public List<String> selectMove() {
        Scanner scanner = new Scanner(System.in);
        String startingSquare;
        String endingSquare;

        while (true) {
            System.out.print("Enter the piece square you want to move and where you want to move it to in chess notation (ex: pawn on e4 to e5, enter: 'e4 e5': ");
            String input = scanner.nextLine().trim();
            System.out.println(input);

            // Split the input by one or more spaces
            String[] parts = input.split("\\s+");

            // Check that exactly two parts were entered and validate both
            if (parts.length == 2 && gameBoard.isLegalMove(parts[0], parts[1])) {
                startingSquare = parts[0];
                endingSquare = parts[1];
                break; // Valid input; exit the loop
            }

            System.out.println("Invalid input. Enter two coordinates separated by a space (e.g., e2 e4).");
        }

        return List.of(startingSquare, endingSquare);
    }
}
