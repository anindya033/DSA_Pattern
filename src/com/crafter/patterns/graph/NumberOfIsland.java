package com.crafter.patterns.graph;

public class NumberOfIsland {
    public static void main(String[] args) {
        // '1' = land, '0' = water
        // this sample grid has 3 islands:
        //   1) the 2x2 block of 1's in the top-left corner
        //   2) the single '1' in the middle
        //   3) the pair of 1's in the bottom-right
        char[][] grid = {
                { '1', '1', '0', '0', '0' },
                { '1', '1', '0', '0', '0' },
                { '0', '0', '1', '0', '0' },
                { '0', '0', '0', '1', '1' }
        };

        int result = numIslands(grid);
        System.out.println("Number of islands: " + result);
    }

    // goes through every cell in the grid, one by one, left to right, top to bottom
    private static int numIslands(char[][] grid) {
        int row = grid.length;      // total number of rows
        int col = grid[0].length;   // total number of columns

        // keeps track of which cells we've already visited
        // 0 = not visited yet, 1 = already visited
        int[][] visited = new int[row][col];

        int numofisland = 0; // total islands found so far

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                // new land found -> new island
                // call dfs starting from this cell
                // dfs will check all 4 sides (up, down, left, right) from here
                // if a side has land, it goes there and again checks its own 4 sides
                // this keeps happening until every connected land cell is found and marked
                // so later, none of these cells get counted as a "new" island again
                if (grid[i][j] == '1' && visited[i][j] == 0) {
                    numofisland++;
                    dfs(i, j, grid, visited);
                }

            }
        }

        return numofisland;
    }

    // this function's only job is to mark one entire island as visited
    // it does NOT count anything itself
    private static void dfs(int row, int col, char[][] grid, int[][] visited) {

        // stop if we stepped outside the grid boundary
        // (went above row 0, below last row, left of col 0, or right of last col)
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length)
            return;

        // only continue if:
        //   - this cell is land ('1'), AND
        //   - we have not already visited it
        // if it's water, or already visited, we do nothing (same as stopping here)
        if (grid[row][col] == '1' && visited[row][col] == 0) {

            // mark this cell visited so we never check it again
            visited[row][col] = 1;

            // now check all 4 neighboring cells from here
            // each of these calls repeats the exact same checks (bounds, land, visited)
            // this is how the island keeps "growing" outward until no more
            // connected land is left to explore
            dfs(row - 1, col, grid, visited); // check cell above
            dfs(row + 1, col, grid, visited); // check cell below
            dfs(row, col - 1, grid, visited); // check cell to the left
            dfs(row, col + 1, grid, visited); // check cell to the right
        }
    }
}