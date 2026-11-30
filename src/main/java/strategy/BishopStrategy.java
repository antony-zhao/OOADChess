package strategy;

import board.Board;

import java.util.List;

public class BishopStrategy extends Strategy {
    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        List<String> moves = bishopMoves(board, startLocation);
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return pseudoLegalMoves(board, startLocation, isWhite);
    }
}
