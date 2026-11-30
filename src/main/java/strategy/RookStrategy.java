package strategy;

import board.Board;

import java.util.List;

public class RookStrategy extends Strategy {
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
}
