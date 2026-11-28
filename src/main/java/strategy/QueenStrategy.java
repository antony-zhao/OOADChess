package strategy;

import java.util.List;
import board.Board;

public class QueenStrategy extends Strategy {
    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        List<String> moves = rookMoves(board, startLocation);
        moves.addAll(bishopMoves(board, startLocation));
        return moves;
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return pseudoLegalMoves(board, startLocation, isWhite);
    }
}
