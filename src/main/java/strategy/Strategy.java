package strategy;

import board.Board;

import java.util.ArrayList;
import java.util.List;

public abstract class Strategy {
    private static final int[][] KNIGHT_OFFSETS = {
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };

    public void move() {}

    public boolean hasMoved() {
        return true;
    }

    // Returns potential squares without considering how it affects the board (so things like checks)
    public abstract List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite);

    // Returns squares attacked by this piece, mostly relevant for something like a pawn that attacks places it doesn't move
    public abstract List<String> attackedSquares(Board board, String startLocation, boolean isWhite);

    public static String offset(String startLocation, int colOffset, int rowOffset) {
        char file = (char) (startLocation.charAt(0) + colOffset);
        char rank = (char) (startLocation.charAt(1) + rowOffset);
        return "" + file + rank;
    }

    protected List<String> rookMoves(Board board, String start) {
        return slidingMoves(board, start, new int[][] {
                {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        }, Board.BOARD_SIZE - 1);
    }

    protected List<String> bishopMoves(Board board, String start) {
        return slidingMoves(board, start, new int[][] {
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        }, Board.BOARD_SIZE - 1);
    }

    protected List<String> slidingMoves(Board board, String start, int[][] directions, int maxDistance) {
        List<String> moves = new ArrayList<>();
        for (int[] direction : directions) {
            for (int distance = 1; distance <= maxDistance; distance++) {
                String square = offset(start, direction[0] * distance, direction[1] * distance);
                if (!Board.isValidSquare(square)) break;
                moves.add(square);
                if (board.pieceAt(square) != null) break;
            }
        }
        return moves;
    }

    protected List<String> knightMoves(String start) {
        List<String> moves = new ArrayList<>();
        for (int[] offset : KNIGHT_OFFSETS) {
            String square = offset(start, offset[0], offset[1]);
            if (Board.isValidSquare(square)) {
                moves.add(square);
            }
        }
        return moves;
    }

    public boolean isPawn() { return false; }
    public boolean isRook() { return false; }
    public boolean isKing() { return false; }
}
