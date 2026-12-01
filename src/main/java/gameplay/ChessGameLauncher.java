package gameplay;

import board.Board;
import observers.ChessBoardDisplay;
import observers.EventBus;

public class ChessGameLauncher {
    public static void main(String[] args) {
        // Setup display
        ChessBoardDisplay display = new ChessBoardDisplay();
        EventBus.getBus().addObserver(display);

        // Setup actual board
        Board board = new Board("default"); // made this default board maker for ease of use
        PlayChess game = new PlayChess(board);

        game.play();
    }
}