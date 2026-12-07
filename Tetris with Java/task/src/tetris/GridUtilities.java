package tetris;

public class GridUtilities {
    final static String EMPTY_SPACE = "-";

    public static void resetGrid(String[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                grid[i][j] = "-";
            }
        }
    }
}
