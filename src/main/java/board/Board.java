package board;

import observers.Context;
import observers.EventBus;
import piece.Piece;
import observers.Context.Builder;
import piece.PieceFactory;

import java.util.ArrayList;
import java.util.List;

public class Board {
    public record Move(String from, String to) {}

    private final List<List<Piece>> board = new ArrayList<>();
    public static final int BOARD_SIZE = 8;
    private boolean whiteTurn = true;
    public int gameOver = 0;
    public Builder turnBuilder;

    public Board() {
        for (int col = 0; col < BOARD_SIZE; col++) {
            List<Piece> file = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) file.add(null);
            board.add(file);
        }
    }

    public Board(String type) {
        this(); // Initializes the 8x8 empty grid first!

        PieceFactory pieceFactory = new PieceFactory();

        if ("default".equalsIgnoreCase(type)) {
            // --- WHITE PIECES (Ranks 1 and 2) ---
            place("a1", pieceFactory.createRook(true));
            place("b1", pieceFactory.createKnight(true));
            place("c1", pieceFactory.createBishop(true));
            place("d1", pieceFactory.createQueen(true));
            place("e1", pieceFactory.createKing(true));
            place("f1", pieceFactory.createBishop(true));
            place("g1", pieceFactory.createKnight(true));
            place("h1", pieceFactory.createRook(true));

            for (char file = 'a'; file <= 'h'; file++) {
                place(file + "2", pieceFactory.createPawn(true));
            }

            // --- BLACK PIECES (Ranks 7 and 8) ---
            for (char file = 'a'; file <= 'h'; file++) {
                place(file + "7", pieceFactory.createPawn(false));
            }

            place("a8", pieceFactory.createRook(false));
            place("b8", pieceFactory.createKnight(false));
            place("c8", pieceFactory.createBishop(false));
            place("d8", pieceFactory.createQueen(false));
            place("e8", pieceFactory.createKing(false));
            place("f8", pieceFactory.createBishop(false));
            place("g8", pieceFactory.createKnight(false));
            place("h8", pieceFactory.createRook(false));
        }
    }

    public int getGameOver() {
        return this.gameOver;
    }

    public static List<Integer> squareToCoordinates(String location) {
        if (!isValidSquare(location)) {
            throw new IllegalArgumentException("Invalid square: " + location);
        }
        int col = location.charAt(0) - 'a';
        int row = location.charAt(1) - '1';
        return List.of(col, row);
    }

    public static String coordinatesToSquare(int col, int row) {
        return "" + (char) ('a' + col) + (char) ('1' + row);
    }

    public static boolean isValidSquare(String location) {
        return location != null && location.length() == 2 &&
                location.charAt(0) >= 'a' && location.charAt(0) <= 'h' &&
                location.charAt(1) >= '1' && location.charAt(1) <= '8';
    }

    public Piece pieceAt(List<Integer> location) {
        return board.get(location.get(0)).get(location.get(1));
    }

    public Piece pieceAt(int col, int row) {
        return board.get(col).get(row);
    }

    public Piece pieceAt(String square) {
        if (!isValidSquare(square)) {
            return null;
        }
        List<Integer> coordinates = squareToCoordinates(square);
        return pieceAt(coordinates);
    }

    public void place(String square, Piece piece) {
        List<Integer> coordinates = squareToCoordinates(square);
        board.get(coordinates.get(0)).set(coordinates.get(1), piece);
    }

    public List<String> legalMoves(String startLocation) {
        if (!isValidSquare(startLocation)) {
            return null;
        }
        Piece piece = pieceAt(startLocation);
        if (piece == null || piece.getSide() != whiteTurn) {
            return null;
        }

        return piece.getStrategy()
                .pseudoLegalMoves(this, startLocation, piece.getSide())
                .stream()
                .filter(to -> isLegalMove(startLocation, to))
                .toList();
    }

    public boolean isLegalMove(String startLocation, String endLocation) {
        if (!isValidSquare(startLocation) || endLocation == null) {
            return false;
        }

        Piece moving = pieceAt(startLocation);
        if (moving == null || moving.getSide() != whiteTurn) {
            return false;
        }

        boolean kingSideCastle = endLocation.equals("O-O");
        boolean queenSideCastle = endLocation.equals("O-O-O");
        boolean castling = moving.getStrategy().isKing() && (kingSideCastle || queenSideCastle);
        if (castling) {
            String destination = resolveKingMove(startLocation, endLocation);
            return moving.getStrategy().pseudoLegalMoves(this, startLocation, moving.getSide())
                    .contains(endLocation)
                    && canCastle(startLocation, destination, moving.getSide());
        }

        if (!isValidSquare(endLocation) || startLocation.equals(endLocation)) {
            return false;
        }

        Piece target = pieceAt(endLocation);
        if (target != null && (target.getSide() == moving.getSide() || target.getStrategy().isKing())) {
            // checkmate logic should be handled elsewhere
            return false;
        }

        if (!moving.getStrategy()
                .pseudoLegalMoves(this, startLocation, moving.getSide())
                .contains(endLocation)) {
            return false;
        }

        return leavesKingSafe(startLocation, endLocation, moving.getSide());
    }

    public boolean isInCheck(boolean whiteSide) {
        String kingSquare = findKing(whiteSide);

        return kingSquare != null && isSquareAttacked(kingSquare, !whiteSide);
    }

    private String resolveKingMove(String from, String to) {
        Piece piece = pieceAt(from);
        if (piece == null || !piece.getStrategy().isKing()) return to;

        return switch (to) {
            case "O-O" -> "g" + from.charAt(1);
            case "O-O-O" -> "c" + from.charAt(1);
            default -> to;
        };
    }

    private boolean canCastle(String from, String to, boolean side) {
        int homeRank = side ? 1 : 8; // white king is at e1 and black king is at e8.
        if (!from.equals("e" + homeRank) ||
                !(to.equals("g" + homeRank) || to.equals("c" + homeRank))) {
            return false;
        }

        Piece king = pieceAt(from); // Checking that the king conditions work for castling
        if (king == null || !king.getStrategy().isKing() || king.getSide() != side
               || king.getStrategy().hasMoved() || isInCheck(side)) {
            return false;
        }

        boolean kingSide = to.charAt(0) == 'g'; // castling to g requires the h rook.
        String rookSquare = (kingSide ? "h" : "a") + homeRank; // otherwise it's using the "a" rook
        Piece rook = pieceAt(rookSquare);

        if (rook == null || rook.getSide() != side
                || !(rook.getStrategy().isRook())
                || rook.getStrategy().hasMoved()) {
            return false;
        }
        String[] squares;
        if (kingSide) {
            squares = new String[]{"f" + homeRank, "g" + homeRank};
        }
        else {
            squares = new String[]{"d" + homeRank, "c" + homeRank, "b" + homeRank};
        }
        for (String square : squares) {
            if (pieceAt(square) != null) {
                return false;
            }
        }


        String transit = (kingSide ? "f" : "d") + homeRank;
        return !isSquareAttacked(transit, !side)
                && !isSquareAttacked(to, !side);
    }

    public boolean isSquareAttacked(String square, boolean byWhite) {
        if (!isValidSquare(square)) {
            return false;
        }
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                Piece piece = pieceAt(col, row);
                if (piece == null || piece.getSide() != byWhite) {
                    continue;
                }
                String from = coordinatesToSquare(col, row);
                if (piece.getStrategy().attackedSquares(this, from, byWhite).contains(square)) {
                    return true;
                }
            }
        }
        return false;
    }

    private String findKing(boolean whiteSide) {
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                Piece piece = pieceAt(col, row);
                if (piece != null && piece.getSide() == whiteSide && piece.getStrategy().isKing()) {
                    return coordinatesToSquare(col, row);
                }
            }
        }
        return null;
    }

    private boolean leavesKingSafe(String from, String to, boolean side) {
        Piece moving = pieceAt(from);
        Piece captured = pieceAt(to);
        place(from, null);
        place(to, moving);
        try {
            return !isInCheck(side);
        } finally {
            place(from, moving);
            place(to, captured);
        }
    }

    public boolean move(String startLocation, String endLocation) {
        turnBuilder = new Builder();
        if (!isLegalMove(startLocation, endLocation)) {
            return false;
        }
        Piece moving = pieceAt(startLocation);
        boolean kingSideCastle = moving.getStrategy().isKing() && endLocation.equals("O-O");
        boolean queenSideCastle = moving.getStrategy().isKing() && endLocation.equals("O-O-O");
        String destination = (kingSideCastle || queenSideCastle)
                ? resolveKingMove(startLocation, endLocation)
                : endLocation;

        Piece captured = pieceAt(destination);
        moving.move();
        place(startLocation, null);
        place(destination, moving);
        if (captured != null) turnBuilder.isCapture(true);
        promote(moving, destination);
        turnBuilder = turnBuilder.isCheck(isInCheck(!whiteTurn));
        turnBuilder = turnBuilder.startLocation(startLocation);
        turnBuilder = turnBuilder.endLocation(destination);

        if (kingSideCastle || queenSideCastle) {
            int homeRank = moving.getSide() ? 1 : 8;
            String rookFrom = (kingSideCastle ? "h" : "a") + homeRank;
            String rookTo = (kingSideCastle ? "f" : "d") + homeRank;
            Piece rook = pieceAt(rookFrom);
            rook.move();
            place(rookFrom, null);
            place(rookTo, rook);
            turnBuilder.isCastle(true);
        }

        whiteTurn = !whiteTurn;
        Context turnContext = turnBuilder.build();
        EventBus.getBus().updateObservers(turnContext);
        return true;
    }

    public void promote(Piece piece, String endLocation) {
        if (piece.getStrategy().isPawn()) {
            if (whiteTurn && endLocation.endsWith("8")) {
                piece.promote();
                turnBuilder = turnBuilder.isPromote(true);
            } else if (!whiteTurn && endLocation.endsWith("1")) {
                piece.promote();
                turnBuilder = turnBuilder.isPromote(true);
            }
        }
    }

    public boolean isGameOver() {
        if (!hasLegalMoves()) {
            if (isInCheck(whiteTurn)) {
                if (whiteTurn) {
                    gameOver = 2; // black won
                }
                else {
                    gameOver = 1; // white won
                }
            }
            else {
                gameOver = 3; // stalemate
            }
            return true;
        }
        return false;
    }

    public boolean hasLegalMoves() {
        return !allLegalMoves().isEmpty();
    }

    public List<Move> allLegalMoves() {
        List<Move> legalMoves = new ArrayList<>();
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                Piece piece = pieceAt(col, row);
                if (piece != null && piece.getSide() == whiteTurn) {
                    String startLocation = coordinatesToSquare(col, row);
                    for (String destination : legalMoves(startLocation)) {
                        legalMoves.add(new Move(startLocation, destination));
                    }
                }
            }
        }
        return legalMoves;
    }
}
