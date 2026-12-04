package adventofcode.y2026;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Day 1: Dusty Shed
 * https://adventofcode.com/2026/day/1
 */
public class Problem01 extends AoCProblem<Long, Problem01> {

    public static void main(String[] args) throws Exception {
        new Problem01().loadResourceAndSolve(false);
    }

    private long[] numbers;

    @Override
    public void processInput(AoCInput input) throws Exception {
        numbers = input.lines().mapToLong(Long::parseLong).toArray();
    }

    /**
     * Analyze your list of IDs.
     * What do you get if you multiply together the three IDs which appear most often?
     */
    @Override
    public Long solvePartOne() throws Exception {
        long result = 0;
        Map<Long, Long> counts = getCounts();
        List<Map.Entry<Long, Long>> topCounts = counts.entrySet().stream()
            .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
            .limit(3)
            .toList();
        result = topCounts.stream().mapToLong(Map.Entry::getKey).reduce(1, (a, b) -> a * b);
        return result;
    }

    private Map<Long, Long> getCounts() {
        Map<Long, Long> counts = Arrays.stream(numbers).boxed()
            .collect(Collectors.groupingBy(n -> n, Collectors.counting()));
        return counts;
    }

    /**
     * Analyze your list of IDs again.
     * What do you get if you multiply together the three IDs which appear least often?
     */
    @Override
    public Long solvePartTwo() throws Exception {
        long result = 0;
        Map<Long, Long> counts = getCounts();
        List<Map.Entry<Long, Long>> topCounts = counts.entrySet().stream()
            .sorted(Map.Entry.<Long, Long>comparingByValue())
            .limit(3)
            .toList();
        result = topCounts.stream().mapToLong(Map.Entry::getKey).reduce(1, (a, b) -> a * b);
        return result;
    }
}
