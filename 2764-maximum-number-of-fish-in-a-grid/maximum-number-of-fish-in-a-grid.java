class Solution {
    int ans, sum;

    void find(int[][] grid, int i, int j) {
        if (i >= grid.length || j >= grid[0].length ||
            i < 0 || j < 0 || grid[i][j] == 0)
            return;

        sum += grid[i][j];
        grid[i][j] = 0;

        find(grid, i + 1, j);
        find(grid, i, j - 1);
        find(grid, i, j + 1);
        find(grid, i - 1, j);
    }

    public int findMaxFish(int[][] grid) {
        ans = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != 0) {
                    sum = 0;
                    find(grid, i, j);
                    ans = Math.max(ans, sum);
                }
            }
        }
        return ans;
    }
}