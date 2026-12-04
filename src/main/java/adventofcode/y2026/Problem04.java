package adventofcode.y2026;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;

/**
 * Day 4: Perilous Pier
 * https://adventofcode.com/2026/day/4
 */
public class Problem04 extends AoCProblem<Long, Problem04> {

    public static void main(String[] args) throws Exception {
        new Problem04().loadResourceAndSolve(false);
    }

    private String[] lines;

    @Override
    public void processInput(AoCInput input) throws Exception {
        lines = input.toArray();
    }

    /**
     * Figure out the fewest number of instructions required
     * to reprint each barcode in the list.
     * What is the total number of required instructions?
     */
    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        for (int i = 0; i < lines.length; ++i) {
            int l = evalPatternLength(lines[i]);
            result += l;
        }
        return result;
    }

    public int evalPatternLength(String str) {
        for (int l = 1; l < str.length(); ++l) {
            String pattern = str.substring(0, l);
            if (match(pattern, str))
                return l;
        }
        return str.length();
    }

    private boolean match(String pattern, String str) {
        char[] pbuffer = pattern.toCharArray();
        int s = 0, p = 0;
        while (s < str.length()) {
            char sc = str.charAt(s);
            char pc = pbuffer[p];
            if (pc == '?') {
                if (sc != '?') {
                    pbuffer[p] = sc;
                }
            } else if (sc != '?' && pc != sc) {
                return false;
            }
            ++s;
            if (++p >= pbuffer.length)
                p = 0;
        }
        return true;
    }

    /**
     * What is the fewest number of instructions required
     * to reprint the single giant barcode?
     */
    @Override
    public Long solvePartTwo() throws Exception {
        String longBarcode = String.join("", lines);
        long result = evalPatternLength(longBarcode);
        return result;
    }
}
