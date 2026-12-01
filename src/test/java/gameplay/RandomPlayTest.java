package gameplay;

import board.Board;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RandomPlayTest {
    @Test
    void fairPlayTest() {
        Random random = new Random(42);

        for (int game = 0; game < 5; game++) {
            Board board = new Board("default");
            int count = 0;

            while (count < 100 && !board.isGameOver()) {
                List<Board.Move> legalMoves = board.allLegalMoves();
                assertFalse(legalMoves.isEmpty(), "A live game must have a legal move");

                Board.Move move = legalMoves.get(random.nextInt(legalMoves.size()));
                assertTrue(board.move(move.from(), move.to()),
                        "Selected move should still be legal: " + move);
                count++;
            }

            assertTrue(count <= 100);
        }
    }

}
