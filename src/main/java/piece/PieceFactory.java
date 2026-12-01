package piece;

import strategy.*;

public class PieceFactory {
    private final Strategy PAWN_STRATEGY = new PawnStrategy();
    private final Strategy KNIGHT_STRATEGY = new KnightStrategy();
    private final Strategy BISHOP_STRATEGY = new BishopStrategy();
    private final Strategy ROOK_STRATEGY = new RookStrategy();
    private final Strategy QUEEN_STRATEGY = new QueenStrategy();
    private final Strategy KING_STRATEGY = new KingStrategy();

    public PieceFactory() {

    }

    public Piece createPawn(boolean isWhite) {
        return new Piece(new PawnStrategy(), isWhite);
    }

    public Piece createKnight(boolean isWhite) {
        return new Piece(new KnightStrategy(), isWhite);
    }

    public Piece createBishop(boolean isWhite) {
        return new Piece(new BishopStrategy(), isWhite);
    }

    public Piece createRook(boolean isWhite) {
        return new Piece(new RookStrategy(), isWhite);
    }

    public Piece createQueen(boolean isWhite) {
        return new Piece(new QueenStrategy(), isWhite);
    }

    public Piece createKing(boolean isWhite) {
        return new Piece(new KingStrategy(), isWhite);
    }
}
