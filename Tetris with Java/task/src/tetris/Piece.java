package tetris;

import java.util.Arrays;
import java.util.HashMap;

public class Piece {
    public final static HashMap<String, Integer[][]> letterToPiece;

    static {
        letterToPiece = new HashMap<>();
        letterToPiece.put("O", new Integer[][]{{4, 14, 15, 5}});
        letterToPiece.put("I", new Integer[][]{{4, 14, 24, 34}, {3, 4, 5, 6}});
        letterToPiece.put("S", new Integer[][]{{5, 4, 14, 13}, {4, 14, 15, 25}});
        letterToPiece.put("Z", new Integer[][]{{4, 5, 15, 16}, {5, 15, 14, 24}});
        letterToPiece.put("L", new Integer[][]{{4, 14, 24, 25}, {5, 15, 14, 13}, {4, 5, 15, 25}, {6, 5, 4, 14}});
        letterToPiece.put("J", new Integer[][]{{5, 15, 25, 24}, {15, 5, 4, 3}, {5, 4, 14, 24}, {4, 14, 15, 16}});
        letterToPiece.put("T", new Integer[][]{{4, 14, 24, 15}, {4, 13, 14, 15}, {5, 15, 25, 14}, {4, 5, 6, 15}});
    }

    public static int getPieceIndex(int[] pieceCoord, int cols) {
        int row = pieceCoord[0];
        int col = pieceCoord[1];

        return cols * row + col;
    }

    public static void addPiece(Integer[] pieceIndexes, String[][] grid, String piece) {
        if (null == pieceIndexes) pieceIndexes = Piece.letterToPiece.get(piece)[0];

        for (Integer pieceIndex : pieceIndexes) {
            int[] gridIdx = Grid.getGridIndex(pieceIndex, grid[0].length);
            grid[gridIdx[0]][gridIdx[1]] = Grid.PIECE;
        }
    }

    public static int[] getPieceIndices(String[][] grid, boolean[][] isPieceStatic) {
        int[][] pieceCoords = Grid.getPieceCoords(grid, isPieceStatic);

        int[] curPieceIndices = new int[]{-1, -1, -1, -1};
        for (int i = 0; i < pieceCoords.length; i++) {
            if (pieceCoords[i][0] != -1 && pieceCoords[i][1] != -1)
                curPieceIndices[i] = Piece.getPieceIndex(pieceCoords[i], grid[0].length);
        }

        return curPieceIndices;
    }

    public static int[] rotatePiece(int[] curPieceIndices, String piece, String[][] grid, boolean[][] isPieceStatic) {
        int[] rotatedPieceIndices = new int[4];
        int cols = grid[0].length;

        if (Grid.isPieceInLastRow(curPieceIndices, grid.length, cols))
            rotatedPieceIndices = curPieceIndices;
        else
            switch (piece) {
                case "O" -> {
                }
                case "I" -> {
                    if (curPieceIndices[1] - curPieceIndices[0] == cols) {
                        rotatedPieceIndices[0] = curPieceIndices[0] - 1;
                        rotatedPieceIndices[1] = curPieceIndices[0];
                        rotatedPieceIndices[2] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[3] = curPieceIndices[0] + 2;
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[1] + cols;
                        rotatedPieceIndices[2] = curPieceIndices[1] + cols * 2;
                        rotatedPieceIndices[3] = curPieceIndices[1] + cols * 3;
                    }
                }
                case "S" -> {
                    if (curPieceIndices[1] - curPieceIndices[0] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[0];
                        rotatedPieceIndices[1] = curPieceIndices[3];
                        rotatedPieceIndices[2] = curPieceIndices[3] + 1;
                        rotatedPieceIndices[3] = curPieceIndices[3] + 1 + cols;
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[0];
                        rotatedPieceIndices[2] = curPieceIndices[1];
                        rotatedPieceIndices[3] = curPieceIndices[1] - 1;
                    }
                }
                case "Z" -> {
                    if (curPieceIndices[1] - curPieceIndices[0] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[1];
                        rotatedPieceIndices[1] = curPieceIndices[2];
                        rotatedPieceIndices[2] = curPieceIndices[2] - 1;
                        rotatedPieceIndices[3] = curPieceIndices[2] - 1 + cols;
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0] - 1;
                        rotatedPieceIndices[1] = curPieceIndices[0];
                        rotatedPieceIndices[2] = curPieceIndices[2];
                        rotatedPieceIndices[3] = curPieceIndices[2] + 1;
                    }
                }
                case "L" -> {
                    if (curPieceIndices[1] - curPieceIndices[0] == cols && curPieceIndices[3] - curPieceIndices[2] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[1] + 1;
                        rotatedPieceIndices[2] = curPieceIndices[1];
                        rotatedPieceIndices[3] = curPieceIndices[1] - 1;
                    } else if (curPieceIndices[2] - curPieceIndices[1] == 1 && curPieceIndices[3] - curPieceIndices[2] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[0] - 1;
                        rotatedPieceIndices[1] = curPieceIndices[0];
                        rotatedPieceIndices[2] = curPieceIndices[3];
                        rotatedPieceIndices[3] = curPieceIndices[3] + cols;
                    } else if (curPieceIndices[1] - curPieceIndices[0] == 1 && curPieceIndices[3] - curPieceIndices[2] == cols) {
                        rotatedPieceIndices[0] = curPieceIndices[1] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[1];
                        rotatedPieceIndices[2] = curPieceIndices[0];
                        rotatedPieceIndices[3] = curPieceIndices[2] - 1;
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0];
                        rotatedPieceIndices[1] = curPieceIndices[3];
                        rotatedPieceIndices[2] = curPieceIndices[3] + cols;
                        rotatedPieceIndices[3] = curPieceIndices[3] + cols + 1;
                    }
                }
                case "J" -> {
                    if (curPieceIndices[0] + cols == curPieceIndices[1] && curPieceIndices[1] + cols == curPieceIndices[3]) {
                        rotatedPieceIndices[0] = curPieceIndices[0] - 2;
                        rotatedPieceIndices[1] = curPieceIndices[0] - 1;
                        rotatedPieceIndices[2] = curPieceIndices[0];
                        rotatedPieceIndices[3] = curPieceIndices[1];
                    } else if (curPieceIndices[1] - curPieceIndices[0] == 1 && curPieceIndices[2] - curPieceIndices[1] == 1
                            && curPieceIndices[3] - curPieceIndices[2] == cols) {
                        rotatedPieceIndices[0] = curPieceIndices[1];
                        rotatedPieceIndices[1] = curPieceIndices[2];
                        rotatedPieceIndices[2] = curPieceIndices[3] - 1;
                        rotatedPieceIndices[3] = curPieceIndices[3] - 1 + cols;
                    } else if (curPieceIndices[1] - curPieceIndices[0] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[0];
                        rotatedPieceIndices[1] = curPieceIndices[2];
                        rotatedPieceIndices[2] = curPieceIndices[2] + 1;
                        rotatedPieceIndices[3] = curPieceIndices[2] + 2;
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[2];
                        rotatedPieceIndices[2] = curPieceIndices[1] + cols;
                        rotatedPieceIndices[3] = curPieceIndices[2] + cols;
                    }
                }
                case "T" -> {
                    if (curPieceIndices[0] + cols == curPieceIndices[1]) {
                        rotatedPieceIndices[0] = curPieceIndices[0];
                        rotatedPieceIndices[1] = curPieceIndices[1] - 1;
                        rotatedPieceIndices[2] = curPieceIndices[1];
                        rotatedPieceIndices[3] = curPieceIndices[2];
                    } else if (curPieceIndices[2] - curPieceIndices[1] == 1
                            && curPieceIndices[3] - curPieceIndices[2] == 1) {
                        rotatedPieceIndices[0] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[1] = curPieceIndices[3];
                        rotatedPieceIndices[2] = curPieceIndices[3] + cols;
                        rotatedPieceIndices[3] = curPieceIndices[3] - 1;
                    } else if (curPieceIndices[0] + cols == curPieceIndices[2]) {
                        rotatedPieceIndices[0] = curPieceIndices[0] - 1;
                        rotatedPieceIndices[1] = curPieceIndices[0];
                        rotatedPieceIndices[2] = curPieceIndices[0] + 1;
                        rotatedPieceIndices[3] = curPieceIndices[2];
                    } else {
                        rotatedPieceIndices[0] = curPieceIndices[0];
                        rotatedPieceIndices[1] = curPieceIndices[3] - 1;
                        rotatedPieceIndices[2] = curPieceIndices[3];
                        rotatedPieceIndices[3] = curPieceIndices[3] - 1 + cols;
                    }
                }
                default -> throw new IllegalStateException("Unexpected value: " + piece);
            }

        rotatedPieceIndices = movePieceDown(rotatedPieceIndices, grid, isPieceStatic);

        return rotatedPieceIndices;
    }

    public static int[] movePieceLeft(int[] curPieceIndices, String[][] grid, boolean[][] isPieceStatic) {
        int[] leftMovedPieceIndices = new int[4];
        int cols = grid[0].length;

        if (Arrays.stream(curPieceIndices).anyMatch(idx -> Grid.getGridIndex(idx, cols)[1] == 0) || Grid.isPieceInLastRow(curPieceIndices, grid.length, grid[0].length)) {
            leftMovedPieceIndices = curPieceIndices;
        } else {
            for (int i = 0; i < curPieceIndices.length; i++) {
                leftMovedPieceIndices[i] = curPieceIndices[i] - 1;
            }
        }

        leftMovedPieceIndices = movePieceDown(leftMovedPieceIndices, grid, isPieceStatic);

        return leftMovedPieceIndices;
    }

    public static int[] movePieceRight(int[] curPieceIndices, String[][] grid, boolean[][] isPieceStatic) {
        int[] rightMovedPieceIndices = new int[4];
        int cols = grid[0].length;

        if (Arrays.stream(curPieceIndices).anyMatch(idx -> Grid.getGridIndex(idx, cols)[1] == cols - 1) || Grid.isPieceInLastRow(curPieceIndices, grid.length, grid[0].length)) {
            rightMovedPieceIndices = curPieceIndices;
        } else {
            for (int i = 0; i < curPieceIndices.length; i++) {
                rightMovedPieceIndices[i] = curPieceIndices[i] + 1;
            }
        }

        rightMovedPieceIndices = movePieceDown(rightMovedPieceIndices, grid, isPieceStatic);

        return rightMovedPieceIndices;
    }

    public static int[] movePieceDown(int[] curPieceIndices, String[][] grid, boolean[][] isPieceStatic) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[] downMovedPieceIndices = new int[4];

        if (Grid.isPieceInLastRow(curPieceIndices, rows, cols)) {
            Grid.makePieceStatic(curPieceIndices, grid, isPieceStatic);
            downMovedPieceIndices = curPieceIndices;
        } else {
            for (int i = 0; i < curPieceIndices.length; i++) {
                downMovedPieceIndices[i] = curPieceIndices[i] + cols;
            }
        }

        return downMovedPieceIndices;
    }

    public static int maxPieceIndex(int rows, int cols) {
        return rows * cols - 1;
    }
}
