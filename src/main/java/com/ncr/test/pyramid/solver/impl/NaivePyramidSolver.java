package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: There is something wrong here. A few things actually... 
 */
public class NaivePyramidSolver implements PyramidSolver {
    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        int bottomRow = pyramid.getRows() - 1;
        long max = 0;
        for (int col = 0; col < pyramid.getData()[bottomRow].length; col++) {
            max = Math.max(max, getTotalAbove(bottomRow, col, pyramid));
        }
        return max;
    }

    private long getTotalAbove(int row, int column, Pyramid pyramid) {
    if (row == 0) {
        return pyramid.get(0, column); // base case: top of pyramid
    }

    long left = 0;
    if (column < pyramid.getData()[row - 1].length) {
        left = getTotalAbove(row - 1, column, pyramid);
    }

    long right = 0;
    if (column + 1 < pyramid.getData()[row - 1].length) {
        right = getTotalAbove(row - 1, column + 1, pyramid);
    }

    return pyramid.get(row, column) + Math.max(left, right);
}

}