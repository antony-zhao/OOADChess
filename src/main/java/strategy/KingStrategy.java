package strategy;

import java.util.List;
import board.Board;

public class KingStrategy extends Strategy {
    private boolean moved = false;

    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        return slidingMoves(board, startLocation, new int[][] {
                        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}
                }, 1);
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return pseudoLegalMoves(board, startLocation, isWhite);
    }

    public void move() {
        moved = true;
    }

    public boolean hasMoved() {
        return moved;
    }

    @Override
    public boolean isKing() {
        return true;
    }
}
