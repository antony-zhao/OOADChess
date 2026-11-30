package piece;

import strategy.*;

public class PieceFactory {
    //private final Strategy PAWN_STRATEGY; // placeholder
    private final Strategy KNIGHT_STRATEGY = new KnightStrategy();
    private final Strategy BISHOP_STRATEGY = new BishopStrategy();
    private final Strategy ROOK_STRATEGY = new RookStrategy();
    private final Strategy QUEEN_STRATEGY = new QueenStrategy();
    private final Strategy KING_STRATEGY = new KingStrategy();

    public PieceFactory() {

    }

    //public Piece createPawn(boolean isWhite) {
    //    return new Piece(PAWN_STRATEGY, isWhite);
    //}

    public Piece createKnight(boolean isWhite) {
        return new Piece(KNIGHT_STRATEGY, isWhite);
    }

    public Piece createBishop(boolean isWhite) {
        return new Piece(BISHOP_STRATEGY, isWhite);
    }

    public Piece createRook(boolean isWhite) {
        return new Piece(ROOK_STRATEGY, isWhite);
    }

    public Piece createQueen(boolean isWhite) {
        return new Piece(QUEEN_STRATEGY, isWhite);
    }

    public Piece createKing(boolean isWhite) {
        return new Piece(KING_STRATEGY, isWhite);
    }
}
