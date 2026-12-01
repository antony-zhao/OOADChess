package piece;

import strategy.*;

public class PieceFactory {
    public PieceFactory() { }

    public Piece createPawn(boolean isWhite) { return new Piece(new PawnStrategy(), isWhite); }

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
