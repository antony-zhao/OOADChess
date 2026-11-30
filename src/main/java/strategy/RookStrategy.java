package strategy;

import board.Board;

import java.util.List;

public class RookStrategy extends Strategy {
    private boolean moved = false;

    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        List<String> moves = rookMoves(board, startLocation);
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return pseudoLegalMoves(board, startLocation, isWhite);
    }

    @Override
    public boolean isRook() {
        return true;
    }

    public void move() {
        moved = true;
    }

    public boolean hasMoved() {
        return moved;
    }
}
