package com.crafter.patterns.graph;

public class FloodFill {

    public static void main(String[] args) {
        // image = , sr = 1, sc = 1, color = 2
        int[][] matx = {
                { 1, 1, 1 }, { 1, 1, 0 }, { 1, 0, 1 }
        };

        int row = 1;
        int col = 1;
        int color = 2;
        int[][] visited = new int[matx.length][matx[0].length];

        System.out.println("Flood FILL :" + java.util.Arrays.deepToString(flowFill(matx, row, col, color)));
    }

    private static int[][] flowFill(int[][] matx, int row, int col, int color) {

        int oldColor = matx[row][col];
       // matx[row][col] = color;
        fillConnected(matx, row, col, oldColor, color);
        return matx;
    }

    private static void fillConnected(int[][] matx, int row, int col, int oldColor, int color) {

        if (row < 0 || row >= matx.length || col < 0 || col >= matx[0].length) {
            return;
        }
        if (matx[row][col] == color) {
            // return;
        }
        if (matx[row][col] == oldColor) {
            oldColor = matx[row][col];
            matx[row][col] = color;

            fillConnected(matx, row - 1, col, oldColor, color);
            fillConnected(matx, row + 1, col, oldColor, color);
            fillConnected(matx, row, col + 1, oldColor, color);
            fillConnected(matx, row, col - 1, oldColor, color);
        }

    }

}
