package tetris;

import java.util.Arrays;

public class Tetris {
    private final String[][] grid;
    private final boolean[][] isPieceStatic;
    private int[][] curPiece;

    public Tetris(int rows, int cols) {
        this.grid = new String[rows][cols];
        this.isPieceStatic = new boolean[rows][cols];
        Grid.resetGrid(grid, isPieceStatic);
    }

    public void movePiece(String moveCommand, String pieceInput) {
        switch (moveCommand) {
            case "rotate" -> rotate(pieceInput);
            case "left" -> moveLeft(pieceInput);
            case "right" -> moveRight(pieceInput);
            case "down" -> moveDown(pieceInput);
        }
    }

    public void rotate(String pieceInput) {
        int[] curPieceIndices = Piece.getPieceIndices(grid, isPieceStatic);

        processMovement(curPieceIndices, "rotate", pieceInput);

        System.out.println(this);
    }

    public void moveLeft(String pieceInput) {
        int[] curPieceIndices = Piece.getPieceIndices(grid, isPieceStatic);

        processMovement(curPieceIndices, "left", pieceInput);

        System.out.println(this);
    }

    public void moveRight(String pieceInput) {
        int[] curPieceIndices = Piece.getPieceIndices(grid, isPieceStatic);

        processMovement(curPieceIndices, "right", pieceInput);

        System.out.println(this);
    }

    public void moveDown(String pieceInput) {
        int[] curPieceIndices = Piece.getPieceIndices(grid, isPieceStatic);

        processMovement(curPieceIndices, "down", pieceInput);

        System.out.println(this);
    }

    public void processMovement(int[] curPieceIndices, String moveDirection, String pieceInput) {
        Integer[] boxedPieceIndices = null;

        if (!Grid.isPieceStatic(curPieceIndices)) {
            if (Grid.touchesAnotherPiece(curPieceIndices, grid))
                Grid.makePieceStatic(curPieceIndices, grid, isPieceStatic);
            else {
                boxedPieceIndices =
                        Arrays.stream(switch (moveDirection) {
                            case "rotate" -> Piece.rotatePiece(curPieceIndices, pieceInput, grid, isPieceStatic);
                            case "left" -> Piece.movePieceLeft(curPieceIndices, grid, isPieceStatic);
                            case "right" -> Piece.movePieceRight(curPieceIndices, grid, isPieceStatic);
                            case "down" -> Piece.movePieceDown(curPieceIndices, grid, isPieceStatic);
                            default -> throw new IllegalStateException("Unexpected value: " + moveDirection);
                        }).boxed().toArray(Integer[]::new);

                curPieceIndices = Arrays.stream(boxedPieceIndices).mapToInt(Integer::intValue).toArray();
                Grid.resetGrid(grid, isPieceStatic);
                Piece.addPiece(boxedPieceIndices, grid, null);

                if (Grid.touchesAnotherPiece(curPieceIndices, grid) || Grid.hasReachedLastRow(curPieceIndices, grid))
                    Grid.makePieceStatic(curPieceIndices, grid, isPieceStatic);
            }
        }
    }

    public void addFirstPieceAndPrint(Integer[] pieceIndexes, String piece) {
        Piece.addPiece(pieceIndexes, grid, piece);
        System.out.println(this);
    }

    public void breakRow() {
        for (int i = 0; i < grid.length; i++) {
            boolean isRowFilled = true;
            for (int j = 0; j < grid[0].length; j++) {
                if (!grid[i][j].equals(Grid.PIECE)) {
                    isRowFilled = false;
                    break;
                }
            }
            if (isRowFilled) {
                Grid.removeRow(i, grid, isPieceStatic);
                Grid.moveRowsDown(i, grid, isPieceStatic);
            }
        }
        System.out.println(this);
    }

    public boolean isGameOver() {
        for (int j = 0; j < isPieceStatic[0].length; j++) {
            boolean columnFilled = true;
            for (boolean[] elem : isPieceStatic) {
                if (!elem[j]) {
                    columnFilled = false;
                    break;
                }
            }
            if (columnFilled) {
                System.out.println("Game Over!");
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        StringBuilder gridStr = new StringBuilder();

        for (String[] strings : grid) {
            for (int j = 0; j < grid[0].length; j++) {
                gridStr.append(strings[j]).append(" ");
            }
            gridStr.append("\n");
        }

        return gridStr.toString();
    }
}
