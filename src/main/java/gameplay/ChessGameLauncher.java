package gameplay;

import board.Board;
import observers.ChessBoardDisplay;
import observers.EventBus;

public class ChessGameLauncher {
    public static void main(String[] args) {
        // 1. Set up the display and register it on the EventBus
        ChessBoardDisplay display = new ChessBoardDisplay();
        EventBus.getBus().addObserver(display);

        // 2. Build the core game objects
        Board board = new Board("default"); //use the basic board setup
        PlayChess game = new PlayChess(board);

        // 3. Hand off control to the game loop
        game.play();
    }
}