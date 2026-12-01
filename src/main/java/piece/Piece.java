package piece;

import strategy.QueenStrategy;
import strategy.Strategy;

public class Piece {
    private final boolean isWhite;
    private Strategy strategy;

    public Piece(Strategy strategy, boolean isWhite) {
        this.isWhite = isWhite;
        this.strategy = strategy;
    }

    public boolean getSide() {
        return isWhite;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void move() {
        this.strategy.move();
    }

    public void promote() { this.strategy = new QueenStrategy();}
}
