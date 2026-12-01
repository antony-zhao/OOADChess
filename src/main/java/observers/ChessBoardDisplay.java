package observers;

import javax.swing.*;
import java.awt.*;

public class ChessBoardDisplay extends Observer {
    private final JFrame frame = new JFrame("Chess Game");
    private final JLabel[][] squares = new JLabel[8][8];
    private final JLabel statusBar = new JLabel("White's Turn", SwingConstants.CENTER);

    private static final Color LIGHT_SQUARE = new Color(240, 217, 181);
    private static final Color DARK_SQUARE = new Color(181, 136, 99);

    public ChessBoardDisplay() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JLabel square = new JLabel("", SwingConstants.CENTER);
                square.setOpaque(true);
                square.setFont(new Font("SansSerif", Font.BOLD, 32));
                squares[row][col] = square;
                boardPanel.add(square);
            }
        }

        resetSquareColors();
        initializeStartingBoard();

        statusBar.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusBar.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        frame.add(boardPanel, BorderLayout.CENTER);
        frame.add(statusBar, BorderLayout.SOUTH);

        frame.setSize(600, 650);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void initializeStartingBoard() {
        String[] backRank = {"R", "N", "B", "Q", "K", "B", "N", "R"};
        for (int col = 0; col < 8; col++) {
            setSquare(0, col, backRank[col], Color.BLACK);
            setSquare(1, col, "P", Color.BLACK);
            setSquare(6, col, "P", Color.WHITE);
            setSquare(7, col, backRank[col], Color.WHITE);
        }
    }

    private void setSquare(int row, int col, String text, Color color) {
        squares[row][col].setText(text);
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
                if ("K".equals(sq.getText()) && opponentKingColor.equals(sq.getForeground())) {
                    sq.setBackground(new Color(220, 70, 70)); // Red highlight for check
                    return;
                }
            }
        }
    }

    @Override
    public void update(Context ctx) {
        SwingUtilities.invokeLater(() -> {
            // 1. Clear any previous check highlight
            resetSquareColors();

            int[] start = parseLocation(ctx.startLocation);
            int[] end = parseLocation(ctx.endLocation);

            JLabel startSq = squares[start[0]][start[1]];
            JLabel endSq = squares[end[0]][end[1]];

            String piece = startSq.getText();
            Color movingColor = startSq.getForeground();

            // 2. Handle promotion
            if (ctx.isPromote) {
                piece = "Q";
            }

            // 3. Move piece (automatically overwrites captured piece)
            endSq.setText(piece);
            endSq.setForeground(movingColor);
            startSq.setText("");

            // 4. Highlight the opponent's King if in check
            if (ctx.isCheck) {
                Color defenderColor = movingColor.equals(Color.WHITE) ? Color.BLACK : Color.WHITE;
                highlightKingInCheck(defenderColor);
            }

            // 5. Update status bar
            String status = ctx.startLocation + " → " + ctx.endLocation;
            if (ctx.isCapture) status += " | Capture!";
            if (ctx.isCheck) status += " | CHECK!";
            statusBar.setText(status);
        });
    }
}