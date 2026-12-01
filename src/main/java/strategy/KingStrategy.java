package strategy;

import java.util.List;
import board.Board;

public class KingStrategy extends Strategy {
    private boolean moved = false;

    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        List<String> moves = slidingMoves(board, startLocation, new int[][] {
                        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}
                }, 1);
        if (!moved) {
            moves.add("O-O");
            moves.add("O-O-O");
        }
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return slidingMoves(board, startLocation, new int[][] {
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        }, 1);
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
