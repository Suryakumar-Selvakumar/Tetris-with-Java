package tetris;

import java.util.HashMap;

public class Pieces {
    private final static String PIECE;
    public final static HashMap<String, Integer[][]> letterToPiece;

    static {
        PIECE = "0";
        letterToPiece = new HashMap<>();
        letterToPiece.put("O", new Integer[][]{{5, 6, 9, 10}});
        letterToPiece.put("I", new Integer[][]{{1, 5, 9, 13}, {4, 5, 6, 7}, {1, 5, 9, 13}, {4, 5, 6, 7}});
        letterToPiece.put("S", new Integer[][]{{6, 5, 9, 8}, {5, 9, 10, 14}, {6, 5, 9, 8}, {5, 9, 10, 14}});
        letterToPiece.put("Z", new Integer[][]{{4, 5, 9, 10}, {2, 5, 6, 9}, {4, 5, 9, 10}, {2, 5, 6, 9}});
        letterToPiece.put("L", new Integer[][]{{1, 5, 9, 10}, {2, 4, 5, 6}, {1, 2, 6, 10}, {4, 5, 6, 8}});
        letterToPiece.put("J", new Integer[][]{{2, 6, 9, 10}, {4, 5, 6, 10}, {1, 2, 5, 9}, {0, 4, 5, 6}});
        letterToPiece.put("T", new Integer[][]{{1, 4, 5, 6}, {1, 4, 5, 9}, {4, 5, 6, 9}, {1, 5, 6, 9}});
    }

    public int[] getGridIndex(int pieceIndex) {
        if (pieceIndex < 4) {
            return new int[]{0, pieceIndex};
        } else if (pieceIndex <= 7) {
            return new int[]{1, pieceIndex - 4};
        } else if (pieceIndex <= 11) {
            return new int[]{2, pieceIndex - 8};
        } else {
            return new int[]{3, pieceIndex - 12};
        }
    }

    public void addPiece(String piece, Integer[] pieceIndexes, String[][] grid) {
        for (int pieceIdx : pieceIndexes) {
            int[] gridIdx = getGridIndex(pieceIdx);
            grid[gridIdx[0]][gridIdx[1]] = PIECE;
        }
    }
}
