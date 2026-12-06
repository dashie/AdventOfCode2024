package adventofcode.y2026;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;

import java.util.*;

/**
 * Day 6: Obscured Airfield
 * https://adventofcode.com/2026/day/6
 */
public class Problem06 extends AoCProblem<String, Problem06> {

    public static void main(String[] args) throws Exception {
        new Problem06().loadResourceAndSolve(false);
    }

    private Map<Long, List<Long>> grid = new HashMap<>();

    @Override
    public void processInput(AoCInput input) throws Exception {
        input.lineExs().forEach(line -> {
            var keyValues = line.split("-");
            var key = keyValues.get(0).getLong();
            var values = keyValues.get(1).splitToLong(",");
            for (var v : values) {
                grid.computeIfAbsent(key, (k) -> new ArrayList<Long>()).add(v);
                grid.computeIfAbsent(v, (k) -> new ArrayList<Long>()).add(key);
            }
        });
    }

    /**
     * Analyze the wire connections described in the instruction manual.
     * What is the ID of the light which is exactly in the middle of the grid?
     */
    @Override
    public String solvePartOne() throws Exception {
        // search corner
        List<Long> corners = grid.entrySet().stream()
            .filter(e -> e.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .toList();

        // build distance map
        List<Map<Long, Integer>> dmaps = corners.stream()
            .map(this::evalDistance)
            .toList();

        // find first node that dist the same to all corners
        long centerLight = 0;
        searchForCenterLight:
        for (var l : grid.keySet()) {
            var dist = dmaps.getFirst().get(l);
            for (var dmap : dmaps) {
                if (dmap.get(l) != dist)
                    continue searchForCenterLight;
            }
            centerLight = l;
            break;
        }
        return Long.toString(centerLight);
    }

    record Step(long light, int dist) {}

    public Map<Long, Integer> evalDistance(Long l0) {
        Map<Long, Integer> dmap = new HashMap<>();
        LinkedList<Step> q = new LinkedList<>();
        q.add(new Step(l0, 0));
        while (!q.isEmpty()) {
            var s = q.removeFirst();
            if (dmap.putIfAbsent(s.light, s.dist) != null) continue;
            for (var l : grid.get(s.light))
                q.add(new Step(l, s.dist + 1));
        }
        return dmap;
    }

    /**
     * Once the lighting system is correctly positioned,
     * what are the coordinates of the light with ID 2026?
     */
    @Override
    public String solvePartTwo() throws Exception {
        List<Long> corners = grid.entrySet().stream()
            .filter(e -> e.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .toList();

        int size = (int) Math.sqrt(grid.size());

        int[][] refs;
        long target;
        if (isUsingSampleResource()) {
            refs = new int[][]{
                {11, 20},
                {10, 22},
                {12, 20}
            };
            target = 7;
        } else {
            refs = new int[][]{
                {47, 30},
                {29, 59},
                {56, 35}
            };
            target = 2026;
        }

        for (var c : corners) {
            for (var dir : List.of(0, 1)) {
                Map<Long, int[]> positions = evalPositions(c, dir);

                // translate
                int[] pos1 = positions.get(1L);
                int[] dp = new int[]{refs[0][0] - pos1[0], refs[0][1] - pos1[1]};

                int[] pos2 = positions.get(2L);
                if (pos2[0] + dp[0] != refs[1][0] || pos2[1] + dp[1] != refs[1][1]) continue;

                int[] pos3 = positions.get(3L);
                if (pos3[0] + dp[0] != refs[2][0] || pos3[1] + dp[1] != refs[2][1]) continue;

                int[] pos2026 = positions.get(target);
                pos2026[0] += dp[0];
                pos2026[1] += dp[1];
                String result = pos2026[0] + "," + pos2026[1];
                return result;
            }
        }

        throw new IllegalStateException("Cannot eval orientation");
    }

    record MatrixStep(long light, int dist, int x, int y) {}

    public Map<Long, int[]> evalPositions(long l0, int dir) {

        Map<Long, int[]> positions = new HashMap<>();

        Set<Long> visited = new HashSet<>();
        visited.add(l0);
        positions.put(l0, new int[]{0, 0});
        var nextLight = grid.get(l0).get(dir);

        // set first row
        LinkedList<MatrixStep> q = new LinkedList<>();
        q.add(new MatrixStep(nextLight, 1, 1, 0));
        while (!q.isEmpty()) {
            var s = q.removeFirst();
            if (!visited.add(s.light)) continue;
            if (grid.get(s.light).size() == 4) continue;
            positions.put(s.light, new int[]{s.x, s.y});
            if (grid.get(s.light).size() == 2) break;
            for (var l : grid.get(s.light))
                q.add(new MatrixStep(l, s.dist + 1, s.x + 1, s.y));
        }

        // set next rows
        q.clear();
        for (var cell : positions.entrySet()) {
            if (cell.getValue()[1] == 0)
                q.add(new MatrixStep(cell.getKey(), 0, cell.getValue()[0], cell.getValue()[1]));
        }
        positions.clear();

        while (!q.isEmpty()) {
            var c = q.removeFirst();
            if (positions.putIfAbsent(c.light, new int[]{c.x, c.y}) != null) continue;
            for (var l : grid.get(c.light))
                q.add(new MatrixStep(l, c.dist + 1, c.x, c.y + 1));
        }

        return positions;
    }
}
