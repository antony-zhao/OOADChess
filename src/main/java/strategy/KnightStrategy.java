package strategy;

import java.util.List;
import board.Board;

public class KnightStrategy extends Strategy {
    @Override
    public List<String> pseudoLegalMoves(Board board, String startLocation, boolean isWhite) {
        return knightMoves(startLocation);
    }

    @Override
    public List<String> attackedSquares(Board board, String startLocation, boolean isWhite) {
        return knightMoves(startLocation);
    }

    @Override
    public boolean isKnight() {
        return true;
    }
}
