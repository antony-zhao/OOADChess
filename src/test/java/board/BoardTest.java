package board;

import org.junit.jupiter.api.Test;
import piece.Piece;
import strategy.KnightStrategy;
import strategy.QueenStrategy;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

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
}