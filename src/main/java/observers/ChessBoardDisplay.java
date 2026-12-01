package observers;

import javax.swing.*;
import java.awt.*;

public class ChessBoardDisplay extends Observer {
    private final JFrame frame = new JFrame("Chess Game");
    private final JLabel[][] squares = new JLabel[8][8];
    private final JLabel statusBar = new JLabel("White's Turn", SwingConstants.CENTER);

    private static final Color LIGHT_SQUARE = new Color(240, 217, 181);
    private static final Color DARK_SQUARE = new Color(181, 136, 99);

    // Filled Unicode chess symbols (colored white/black via foreground)
    private static final String KING   = "\u265A"; // ♚
    private static final String QUEEN  = "\u265B"; // ♛
    private static final String ROOK   = "\u265C"; // ♜
    private static final String BISHOP = "\u265D"; // ♝
    private static final String KNIGHT = "\u265E"; // ♞
    private static final String PAWN   = "\u265F"; // ♟

    public ChessBoardDisplay() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // 1. Build the 8x8 Board Grid
        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JLabel square = new JLabel("", SwingConstants.CENTER);
                square.setOpaque(true);
                square.setFont(new Font("SansSerif", Font.PLAIN, 40));
                squares[row][col] = square;
                boardPanel.add(square);
            }
        }

        // 2. Build Rank Labels (8 down to 1) on the Left
        JPanel rankPanel = new JPanel(new GridLayout(8, 1));
        rankPanel.setPreferredSize(new Dimension(30, 0));
        for (int row = 0; row < 8; row++) {
            JLabel rankLabel = new JLabel(String.valueOf(8 - row), SwingConstants.CENTER);
            rankLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            rankPanel.add(rankLabel);
        }

        // 3. Build File Labels (a through h) on the Bottom
        JPanel filePanel = new JPanel(new GridLayout(1, 8));
        filePanel.setBorder(BorderFactory.createEmptyBorder(4, 30, 4, 0)); // 30px left offset matches rankPanel
        for (char file = 'a'; file <= 'h'; file++) {
            JLabel fileLabel = new JLabel(String.valueOf(file), SwingConstants.CENTER);
            fileLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            filePanel.add(fileLabel);
        }

        // 4. Combine Board + Rank/File Labels into a Wrapper Panel
        JPanel boardWithLabels = new JPanel(new BorderLayout());
        boardWithLabels.add(rankPanel, BorderLayout.WEST);
        boardWithLabels.add(boardPanel, BorderLayout.CENTER);
        boardWithLabels.add(filePanel, BorderLayout.SOUTH);

        resetSquareColors();
        initializeStartingBoard();

        // 5. Configure Status Bar
        statusBar.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusBar.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        frame.add(boardWithLabels, BorderLayout.CENTER);
        frame.add(statusBar, BorderLayout.SOUTH);

        frame.setSize(640, 680);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void initializeStartingBoard() {
        String[] backRank = {ROOK, KNIGHT, BISHOP, QUEEN, KING, BISHOP, KNIGHT, ROOK};
        for (int col = 0; col < 8; col++) {
            setSquare(0, col, backRank[col], Color.BLACK);
            setSquare(1, col, PAWN, Color.BLACK);
            setSquare(6, col, PAWN, Color.WHITE);
            setSquare(7, col, backRank[col], Color.WHITE);
        }
    }

    private void setSquare(int row, int col, String symbol, Color color) {
        squares[row][col].setText(symbol);
        squares[row][col].setForeground(color);
    }

    private void resetSquareColors() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean isLight = (row + col) % 2 == 0;
                squares[row][col].setBackground(isLight ? LIGHT_SQUARE : DARK_SQUARE);
            }
        }
    }

    private int[] parseLocation(String loc) {
        int col = loc.toLowerCase().charAt(0) - 'a';
        int row = 8 - Character.getNumericValue(loc.charAt(1));
        return new int[]{row, col};
    }

    private void highlightKingInCheck(Color opponentKingColor) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JLabel sq = squares[row][col];
                if (KING.equals(sq.getText()) && opponentKingColor.equals(sq.getForeground())) {
                    sq.setBackground(new Color(220, 70, 70));
                    return;
                }
            }
        }
    }

    @Override
    public void update(Context ctx) {
        SwingUtilities.invokeLater(() -> {
            resetSquareColors();

            int[] start = parseLocation(ctx.startLocation);
            int[] end = parseLocation(ctx.endLocation);

            JLabel startSq = squares[start[0]][start[1]];
            JLabel endSq = squares[end[0]][end[1]];

            String piece = startSq.getText();
            Color movingColor = startSq.getForeground();

            // Promote Pawn to Queen symbol
            if (ctx.isPromote) {
                piece = QUEEN;
            }

            if (ctx.isCastle) {
                int rank = ctx.startLocation.charAt(1) == '1' ? 7 : 0;
                boolean kingSide = ctx.endLocation.charAt(0) == 'g';
                int rookFromCol = kingSide ? 7 : 0;
                int rookToCol = kingSide ? 5 : 3;
                JLabel rookFrom = squares[rank][rookFromCol];
                JLabel rookTo = squares[rank][rookToCol];
                rookTo.setText(rookFrom.getText());
                rookTo.setForeground(rookFrom.getForeground());
                rookFrom.setText("");
            }

            endSq.setText(piece);
            endSq.setForeground(movingColor);
            startSq.setText("");

            if (ctx.isCheck) {
                Color defenderColor = movingColor.equals(Color.WHITE) ? Color.BLACK : Color.WHITE;
                highlightKingInCheck(defenderColor);
            }

            String status = ctx.startLocation + " → " + ctx.endLocation;
            if (ctx.isCapture) status += " | Capture!";
            if (ctx.isCheck) status += " | CHECK!";
            statusBar.setText(status);
        });
    }
}