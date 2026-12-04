package adventofcode.y2026;

import adventofcode.commons.*;

/**
 * Day 3: Foggy Forest
 * https://adventofcode.com/2026/day/3
 */
public class Problem03 extends AoCProblem<Long, Problem03> {

    public static void main(String[] args) throws Exception {
        new Problem03().loadResourceAndSolve(false);
    }

    private Board<Character> board;

    @Override
    public void processInput(AoCInput input) throws Exception {
        board = input.toCharBoard();
    }

    /**
     * Analyze your map again. Allowing for rotated squares,
     * how many squares does the map contain?
     */
    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        result = board.forEach((p, v) -> {
            if (v != '#') return 0;
            int count = 0;
            for (int l = 1; l < board.N; l++) {
                Vector vc = new Vector(0, l);
                Point p1 = p.translate(vc);
                Point p2 = p1.translate(vc.rotate90R());
                Point p3 = p2.translate(vc.rotate180());
                if (board.get(p1, ' ') == '#'
                    && board.get(p2, ' ') == '#'
                    && board.get(p3, ' ') == '#') {
                    count++;
                }
            }
            return count;
        });
        return result;
    }

    /**
     * Analyze your map of all the trees in the area.
     * How many squares does the map contain?
     */
    @Override
    public Long solvePartTwo() throws Exception {
        long result = 0;
        result = board.forEach((p, v) -> {
            if (v != '#') return 0;
            int count = 0;
            for (int x = p.x + 1; x < board.N; x++) {
                for (int y = p.y; y < board.M; y++) {
                    Vector vc = board.vector(p, new Point(x, y));
                    Point p1 = p.translate(vc);
                    Point p2 = p1.translate(vc.rotate90R());
                    Point p3 = p2.translate(vc.rotate180());
                    if (board.get(p1, ' ') == '#'
                        && board.get(p2, ' ') == '#'
                        && board.get(p3, ' ') == '#') {
                        count++;
                    }
                }
            }
            return count;
        });
        return result;
    }
}
