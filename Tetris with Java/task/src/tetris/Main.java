package tetris;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String gridDimensionsInput = "";
        do {
            gridDimensionsInput = sc.nextLine().trim();
        } while (gridDimensionsInput.isEmpty());

        int[] gridDimensions = Arrays.stream(gridDimensionsInput.split(" ")).mapToInt(Integer::parseInt).toArray();

        Tetris tetris = new Tetris(gridDimensions[1], gridDimensions[0]);
        System.out.println(tetris);

        String pieceInput = "";

        boolean isGameOn = true;
        while (isGameOn && !tetris.isGameOver()) {
            String gameInput = sc.next();

            switch (gameInput) {
                case "piece":
                    pieceInput = sc.next();
                    tetris.addFirstPieceAndPrint(null, pieceInput);
                    break;
                case "rotate", "left", "right", "down":
                    tetris.movePiece(gameInput, pieceInput);
                    break;
                case "break":
                    tetris.breakRow();
                    break;
                case "exit":
                    isGameOn = false;
                    break;
            }

            if (gameInput.equals("exit")) break;
        }
    }
}
