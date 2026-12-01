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
            if (hasMoved()) {
                moves.addAll(slidingMoves(board, startLocation, new int[][] { {0, 1} }, 1));
            } else {
                moves.addAll(slidingMoves(board, startLocation, new int[][] { {0, 1} }, 2));
            }
            String diag1 = offset(startLocation, 1, 1);
            String diag2 = offset(startLocation, 1, -1);
            if (board.pieceAt(diag1) != null) {
                moves.add(diag1);
            }
            if (board.pieceAt(diag2) != null) {
                moves.add(diag2);
            }
        } else {
            if (hasMoved()) {
                moves.addAll(slidingMoves(board, startLocation, new int[][] { {0, -1} }, 1));
            } else {
                moves.addAll(slidingMoves(board, startLocation, new int[][] { {0, -1} }, 2));
            }
            String diag1 = offset(startLocation, -1, 1);
            String diag2 = offset(startLocation, -1, -1);
            if (board.pieceAt(diag1) != null) {
                moves.add(diag1);
            }
            if (board.pieceAt(diag2) != null) {
                moves.add(diag2);
            }
        }
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        if (isWhite) {
            return slidingMoves(board, startLocation, new int[][] { {1, 1}, {1, -1} }, 1);
        } else {
            return slidingMoves(board, startLocation, new int[][] { {-1, 1}, {-1, -1} }, 1);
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
