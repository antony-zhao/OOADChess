package gameplay;

import board.Board;
import org.junit.jupiter.api.Test;
import piece.Piece;
import piece.PieceFactory;
import strategy.Strategy;

public class PlayChessTest {
    @Test
    public void testGameOver() {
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
}
