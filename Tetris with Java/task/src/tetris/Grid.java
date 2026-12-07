package tetris;

import java.util.Arrays;

public class Grid {
    final static String EMPTY_SPACE = "-";
    final static String PIECE = "0";

    public static void resetGrid(String[][] grid, boolean[][] isPieceStatic) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!isPieceStatic[i][j])
                    grid[i][j] = EMPTY_SPACE;
            }
        }
    }

    public static int[] getGridIndex(int pieceIndex, int cols) {
        int rowCount = (int) Math.floor((double) pieceIndex / cols);

        return new int[]{rowCount, pieceIndex - cols * rowCount};
    }

    public static int[][] getGridIndices(int[] curPieceIndices, String[][] grid) {
        int[][] gridIndices = new int[4][2];
        for (int i = 0; i < curPieceIndices.length; i++) {
            int[] gridIdx = getGridIndex(curPieceIndices[i], grid[0].length);
            gridIndices[i] = gridIdx;
        }

        return gridIndices;
    }

    public static int[][] getPieceCoords(String[][] grid, boolean[][] isPieceStatic) {
        int[][] pieceCoords = new int[4][2];
        int x = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j].equals(Grid.PIECE)) {
                    if (!isPieceStatic[i][j]) {
                        pieceCoords[x] = new int[]{i, j};
                        x++;
                    }
                    if (x == 4) break;
                }
            }
            if (x == 4) break;
        }

        return pieceCoords;
    }

    public static boolean isPieceInLastRow(int[] pieceIndices, int rows, int cols) {
        return Arrays.stream(pieceIndices).anyMatch(i -> i + cols > Piece.maxPieceIndex(rows,
                cols));
    }

    public static void makePieceStatic(int[] pieceIndices, String[][] grid, boolean[][] isPieceStatic) {
        for (int pieceIndex : pieceIndices) {
            int[] gridIdx = getGridIndex(pieceIndex, grid[0].length);
            grid[gridIdx[0]][gridIdx[1]] = PIECE;
            isPieceStatic[gridIdx[0]][gridIdx[1]] = true;
        }
    }

    public static boolean isPieceStatic(int[] pieceIndices) {
        return Arrays.stream(pieceIndices).allMatch(i -> i == pieceIndices[0]);
    }

    public static int getMaxRow(int[][] gridIndices) {
        int maxRow = Integer.MIN_VALUE;

        for (int[] gridIndex : gridIndices) {
            maxRow = Math.max(maxRow, gridIndex[0]);
        }

        return maxRow;
    }

    public static boolean touchesAnotherPiece(int[] curPieceIndices, String[][] grid) {
        int[][] gridIndices = getGridIndices(curPieceIndices, grid);
        int maxRow = getMaxRow(gridIndices);

        for (int[] gridIdx : gridIndices) {
            if (gridIdx[0] < grid.length - 1 && gridIdx[0] == maxRow && grid[gridIdx[0] + 1][gridIdx[1]].equals(PIECE))
                return true;
        }

        return false;
    }

    public static void removeRow(int rowIdx, String[][] grid, boolean[][] isPieceStatic) {
        for (int j = 0; j < grid[rowIdx].length; j++) {
            grid[rowIdx][j] = EMPTY_SPACE;
            isPieceStatic[rowIdx][j] = false;
        }
    }


    public static void moveRowsDown(int rowIdx, String[][] grid, boolean[][] isPieceStatic) {
        for (int i = rowIdx - 1; i >= 0; i--)
            for (int j = 0; j < grid[rowIdx].length; j++) {
                grid[i + 1][j] = grid[i][j];
                grid[i][j] = EMPTY_SPACE;
                isPieceStatic[i + 1][j] = isPieceStatic[i][j];
                isPieceStatic[i][j] = false;
            }
    }

    public static boolean hasReachedLastRow(int[] curPieceIndices, String[][] grid) {
        int[][] gridIndices = getGridIndices(curPieceIndices, grid);
        int maxRow = getMaxRow(gridIndices);

        for (int[] gridIdx : gridIndices) {
            if (gridIdx[0] == maxRow && gridIdx[0] == grid.length - 1)
                return true;
        }

        return false;
    }
}
