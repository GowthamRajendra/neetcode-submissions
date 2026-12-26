class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < cols; j++)
            {
                if (grid[i][j] == 1)
                {
                    for (int[] dir : directions) 
                    {
                        int r = dir[0] + i;
                        int c = dir[1] + j;

                        if (r >= rows || c >= cols || r < 0 || c < 0 || grid[r][c] == 0)
                        {
                            perimeter++;
                        }
                    }

                    // if (i + 1 >= rows || grid[i+1][j] == 0)
                    // {
                    //     perimeter++;
                    // }

                    // if (i - 1 < 0 || grid[i-1][j] == 0)
                    // {
                    //     perimeter++;
                    // }

                    // if (j + 1 >= cols || grid[i][j+1] == 0)
                    // {
                    //     perimeter++;
                    // }

                    // if (j - 1 < 0 || grid[i][j-1] == 0)
                    // {
                    //     perimeter++;
                    // }
                }
            } 
        }


        return perimeter;
    }
}