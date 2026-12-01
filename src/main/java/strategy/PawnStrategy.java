package strategy;

import board.Board;

import java.util.List;

public class PawnStrategy extends Strategy {
    private boolean moved = false;

    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        if (isWhite) {
            if (hasMoved()) {

                return slidingMoves(board, startLocation, new int[][] { {0, 1} }, 1);
            } else {
                return slidingMoves(board, startLocation, new int[][] { {0, 1} }, 2);
            }
        } else {
            if (hasMoved()) {
                return slidingMoves(board, startLocation, new int[][] { {0, -1} }, 1);
            } else {
                return slidingMoves(board, startLocation, new int[][] { {0, -1} }, 2);
            }
        }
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
