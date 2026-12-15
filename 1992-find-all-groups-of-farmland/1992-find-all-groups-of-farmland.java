
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int row = i;
                    int col = j;

                    // Find bottom-right row
                    while (row < m && land[row][j] == 1) {
                        row++;
                    }

                    // Find bottom-right column
                    while (col < n && land[i][col] == 1) {
                        col++;
                    }

                    // Store coordinates
                    result.add(new int[]{
                        i, j, row - 1, col - 1
                    });

                    // Mark the complete group as visited
                    for (int r = i; r < row; r++) {
                        for (int c = j; c < col; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
