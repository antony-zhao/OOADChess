package gameplay;

import board.Board;
import org.junit.jupiter.api.Test;
import piece.Piece;
import piece.PieceFactory;
import strategy.Strategy;

public class PlayChessTest {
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
        PlayChess game = new PlayChess(board);
        game.play();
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
        PlayChess game = new PlayChess(board);
        game.play();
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
        PlayChess game = new PlayChess(board);
        game.play();
    }
}
