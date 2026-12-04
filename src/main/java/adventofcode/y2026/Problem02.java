package adventofcode.y2026;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;

/**
 * Day 2: Fulminating Farmland
 * https://adventofcode.com/2026/day/2
 */
public class Problem02 extends AoCProblem<Long, Problem02> {

    public static void main(String[] args) throws Exception {
        new Problem02().loadResourceAndSolve(false);
    }

    private char[] PATTERN = "roygbv".toCharArray();

    private int[][] COSTS = new int[][]{
        {6, 1, 2, 3, 4, 5}, // r
        {5, 6, 1, 2, 3, 4}, // o
        {4, 5, 6, 1, 2, 3}, // y
        {3, 4, 5, 6, 1, 2}, // g
        {2, 3, 4, 5, 6, 1}, // b
        {1, 2, 3, 4, 5, 6}  // v
    };

    private int[][] PRIORITY = new int[][]{
        {0, 5, 4, 3, 2, 1}, // r
        {1, 0, 5, 4, 3, 2}, // o
        {2, 1, 0, 5, 4, 3}, // y
        {3, 2, 1, 0, 5, 4}, // g
        {4, 3, 2, 1, 0, 5}, // b
        {5, 4, 3, 2, 1, 0}  // v
    };

    private int[] program;

    @Override
    public void processInput(AoCInput input) throws Exception {
        program = input.toString().chars().map(c -> switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new IllegalArgumentException("Invalid color: " + (char) c);
        }).toArray();
    }

    /**
     * However, the robot's actual program is much longer.
     * Starting at a red waypoint, what distance would the program cause the robot to travel?
     */
    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        int c = 0; // pattern index
        int i = 0; // program index
        while (i < program.length) {
            result += COSTS[c][program[i]];
            c = program[i];
            i++;
        }
        return result;
    }

    /**
     *
     */
    @Override
    public Long solvePartTwo() throws Exception {
        long result = 0;

        int counts[] = new int[6];
        for (int i = 0; i < program.length; i++) {
            counts[program[i]]++;
        }

        int c = 0;
        color: for (int i = 0; i < 6; i++) {
            for (int p = 0; p < PRIORITY[c].length; p++) {
                int nextc = PRIORITY[c][p];
                if (counts[nextc] > 0) {
                    result += COSTS[c][nextc] + (counts[nextc] - 1) * 6;
                    counts[nextc] = 0;
                    c = nextc;
                    continue color;
                }
            }
            break;
        }

        return result;
    }
}
