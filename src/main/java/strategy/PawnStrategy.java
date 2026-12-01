package strategy;

import board.Board;

import java.util.ArrayList;
import java.util.List;

public class PawnStrategy extends Strategy {
    private boolean moved = false;

    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        List<String> moves = new ArrayList<>();
        if (isWhite) {
            if (!hasMoved()) {
                moves.addAll(slidingMoves(board, startLocation, new int[][]{{0, 1}}, 2));
            } else {
                moves.addAll(slidingMoves(board, startLocation, new int[][]{{0, 1}}, 1));
            }
            String leftCapture = offset(startLocation, -1, 1);
            String rightCapture = offset(startLocation, 1, 1);
            if (Board.isValidSquare(leftCapture) && board.pieceAt(leftCapture) != null) {
                moves.add(leftCapture);
            }
            if (Board.isValidSquare(rightCapture) && board.pieceAt(rightCapture) != null) {
                moves.add(rightCapture);
            }
        } else {
            if (!hasMoved()) {
                moves.addAll(slidingMoves(board, startLocation, new int[][]{{0, -1}}, 2));
            } else {
                moves.addAll(slidingMoves(board, startLocation, new int[][]{{0, -1}}, 1));
            }
            String leftCapture = offset(startLocation, -1, -1);
            String rightCapture = offset(startLocation, 1, -1);
            if (Board.isValidSquare(leftCapture) && board.pieceAt(leftCapture) != null) {
                moves.add(leftCapture);
            }
            if (Board.isValidSquare(rightCapture) && board.pieceAt(rightCapture) != null) {
                moves.add(rightCapture);
            }
        }
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        if (isWhite) {
            return slidingMoves(board, startLocation, new int[][]{{-1, 1}, {1, 1}}, 1);
        } else {
            return slidingMoves(board, startLocation, new int[][]{{-1, -1}, {1, -1}}, 1);
        }
    }

    public void move() {
        moved = true;
    }

    public boolean hasMoved() {
        return moved;
    }

    @Override
    public boolean isPawn() { return true; }
}
