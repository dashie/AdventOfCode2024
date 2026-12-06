package adventofcode.y2015;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;
import adventofcode.commons.PatternEx;

import java.util.Arrays;

public class Problem02 extends AoCProblem<Long, Problem02> {

    public static void main(String[] args) throws Exception {
        new Problem02().loadResourceAndSolve(false);
    }

    private PatternEx pattern = PatternEx.compile("(\\d+)x(\\d+)x(\\d+)");
    private long[][] data;

    @Override
    public void processInput(AoCInput input) throws Exception {
        data = input
            .lines()
            .map(pattern::findGroups)
            .map(strs -> new long[]{Long.valueOf(strs[1]), Long.valueOf(strs[2]), Long.valueOf(strs[3])})
            .peek(dimensions -> Arrays.sort(dimensions))
            .toArray(long[][]::new);
    }

    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        for (int i = 0; i < data.length; i++) {
            result += 3 * data[i][0] * data[i][1]
                + 2 * data[i][0] * data[i][2]
                + 2 * data[i][1] * data[i][2];
        }
        return result;
    }

    @Override
    public Long solvePartTwo() throws Exception {
        long result = 0;
        for (int i = 0; i < data.length; i++) {
            result += 2 * data[i][0] + 2 * data[i][1]
                + data[i][0] * data[i][1] * data[i][2];
        }
        return result;
    }
}
