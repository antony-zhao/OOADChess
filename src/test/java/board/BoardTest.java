package board;

import gameplay.PlayChess;
import org.junit.jupiter.api.Test;
import piece.Piece;
import piece.PieceFactory;
import strategy.KnightStrategy;
import strategy.QueenStrategy;
import strategy.KingStrategy;
import strategy.PawnStrategy;
import strategy.RookStrategy;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    public void testMoveKnightToValidSquare() {
        Board board = new Board();
        Piece knight = new Piece(new KnightStrategy(), true);
        board.place("a1", knight);

        board.move("a1", "b3");

        assertNull(board.pieceAt(Board.squareToCoordinates("a1")));
        assertSame(knight, board.pieceAt(Board.squareToCoordinates("b3")));
    }

    @Test
    public void testInvalidKnightMoveLeavesPieceInPlace() {
        Board board = new Board();
        Piece knight = new Piece(new KnightStrategy(), true);
        board.place("a1", knight);

        board.move("a1", "a2");

        assertSame(knight, board.pieceAt(Board.squareToCoordinates("a1")));
        assertNull(board.pieceAt(Board.squareToCoordinates("a2")));
    }

    @Test
    public void testMoveQueenToValidSquare() {
        Board board = new Board();
        Piece queen = new Piece(new QueenStrategy(), true);
        board.place("a1", queen);

        board.move("a1", "a8");

        assertNull(board.pieceAt(Board.squareToCoordinates("a1")));
        assertSame(queen, board.pieceAt(Board.squareToCoordinates("a8")));
    }

    @Test
    public void testInvalidQueenMoveLeavesPieceInPlace() {
        Board board = new Board();
        Piece queen = new Piece(new QueenStrategy(), true);
        board.place("a1", queen);

        board.move("a1", "b3");

        assertSame(queen, board.pieceAt(Board.squareToCoordinates("a1")));
        assertNull(board.pieceAt(Board.squareToCoordinates("b3")));
    }

    @Test
    public void testPromotion() {
        Board board = new Board();
        Piece pawn = new Piece(new PawnStrategy(), true);
        board.place("a1", new Piece(new KingStrategy(), true));
        board.place("h8", new Piece(new KingStrategy(), false));
        board.place("e7", pawn);

        assertTrue(board.move("e7", "e8"));
        assertSame(pawn, board.pieceAt("e8"));
        assertTrue(pawn.getStrategy() instanceof QueenStrategy);
    }

    @Test
    public void testKingsideCastle() {
        Board board = new Board();
        Piece king = new Piece(new KingStrategy(), true);
        Piece rook = new Piece(new RookStrategy(), true);
        board.place("e1", king);
        board.place("h1", rook);
        board.place("e8", new Piece(new KingStrategy(), false));

        assertTrue(board.move("e1", "O-O"));
        assertSame(king, board.pieceAt("g1"));
        assertSame(rook, board.pieceAt("f1"));
        assertNull(board.pieceAt("e1"));
        assertNull(board.pieceAt("h1"));
    }

    @Test
    public void testQueensideCastle() {
        Board board = new Board();
        Piece king = new Piece(new KingStrategy(), true);
        Piece rook = new Piece(new RookStrategy(), true);
        board.place("e1", king);
        board.place("a1", rook);
        board.place("e8", new Piece(new KingStrategy(), false));

        assertTrue(board.move("e1", "O-O-O"));
        assertSame(king, board.pieceAt("c1"));
        assertSame(rook, board.pieceAt("d1"));
        assertNull(board.pieceAt("e1"));
        assertNull(board.pieceAt("a1"));
    }

    @Test
    public void testBlackWin() {
        Board board = new Board();
        PieceFactory pieceFactory = new PieceFactory();
        Piece blackQueen1 = pieceFactory.createQueen(false);
        Piece blackQueen2 = pieceFactory.createQueen(false);
        Piece whiteKing = pieceFactory.createKing(true);
        board.place("a1", blackQueen1);
        board.place("a2", whiteKing);
        board.place("a3", blackQueen2);
        assertTrue(board.isGameOver());
        assertSame(2, board.getGameOver());
    }

    @Test
    public void testWhiteWin() {
        Board board = new Board();
        PieceFactory pieceFactory = new PieceFactory();
        Piece whiteQueen1 = pieceFactory.createQueen(true);
        Piece whiteQueen2 = pieceFactory.createQueen(true);
        Piece blackKing = pieceFactory.createKing(false);
        board.place("a1", whiteQueen1);
        board.place("a2", blackKing);
        board.place("a8", whiteQueen2);
        board.move("a8", "a3");
        assertTrue(board.isGameOver());
        assertTrue(whiteQueen1.getStrategy().hasMoved());
        assertFalse(whiteQueen1.getStrategy().isRook());
        assertSame(1, board.getGameOver());
    }

    @Test
    public void testStalemate() {
        Board board = new Board();
        PieceFactory pieceFactory = new PieceFactory();
        Piece blackQueen1 = pieceFactory.createQueen(false);
        Piece blackQueen2 = pieceFactory.createQueen(false);
        Piece blackQueen3 = pieceFactory.createQueen(false);
        Piece whiteKing = pieceFactory.createKing(true);
        board.place("c4", blackQueen1);
        board.place("e4", blackQueen2);
        board.place("a1", blackQueen3);
        board.place("d2", whiteKing);
        assertTrue(board.isGameOver());
        assertSame(3, board.getGameOver());
    }
}
