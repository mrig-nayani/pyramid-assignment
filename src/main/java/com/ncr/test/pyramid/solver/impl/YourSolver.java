package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

public class YourSolver implements PyramidSolver {

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        int rows = pyramid.getRows();
        int[][] data = pyramid.getData();

        // Clone data into a long[][] dp array
        long[][] dp = new long[rows][];
        for (int i = 0; i < rows; i++) {
            dp[i] = new long[data[i].length];
            for (int j = 0; j < data[i].length; j++) {
                dp[i][j] = data[i][j];
            }
        }

        // Bottom to top: propagate values upward
        for (int row = rows - 1; row > 0; row--) {
            for (int col = 0; col < dp[row].length; col++) {
                // Update both possible parents in the row above
                if (col < dp[row - 1].length) {
                    dp[row - 1][col] = Math.max(dp[row - 1][col], dp[row][col] + data[row - 1][col]);
                }
                if (col + 1 < dp[row - 1].length) {
                    dp[row - 1][col + 1] = Math.max(dp[row - 1][col + 1], dp[row][col] + data[row - 1][col + 1]);
                }
            }
        }

        // Max value at the top row
        long max = 0;
        for (long v : dp[0]) {
            max = Math.max(max, v);
        }
        return max;
    }
}
