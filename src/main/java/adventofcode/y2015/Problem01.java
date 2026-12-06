package adventofcode.y2015;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;

public class Problem01 extends AoCProblem<Long, Problem01> {

    public static void main(String[] args) throws Exception {
        new Problem01().loadResourceAndSolve(false);
    }

    private String data;

    @Override
    public void processInput(AoCInput input) throws Exception {
        data = input.toString();
    }

    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        for (int i = 0; i < data.length(); i++) {
            result += (data.charAt(i) == '(') ? 1 : -1;
        }
        return result;
    }

    @Override
    public Long solvePartTwo() throws Exception {
        long result = 0;
        for (int i = 0; i < data.length(); i++) {
            result += (data.charAt(i) == '(') ? 1 : -1;
            if (result == -1) {
                return i + 1L;
            }
        }
        throw new IllegalStateException();
    }
}
