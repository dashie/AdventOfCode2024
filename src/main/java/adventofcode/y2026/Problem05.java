package adventofcode.y2026;

import adventofcode.commons.AoCInput;
import adventofcode.commons.AoCProblem;
import adventofcode.commons.MatcherEx;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Day 5: Rhythmic Factory
 * https://adventofcode.com/2026/day/5
 */
public class Problem05 extends AoCProblem<Long, Problem05> {

    public static void main(String[] args) throws Exception {
        new Problem05().loadResourceAndSolve(false);
    }

    public enum OpType {
        OP_DIGIT,
        OP_MUL,
        OP_DIV,
        OP_RPL,
        OP_OCT,
        OP_BKSP;
    }

    public record Op(String key, OpType type, Long value, Long oldValue) {

        public Op(String key, OpType type) {
            this(key, type, null, null);
        }

        public Op(String key, OpType type, Long value) {
            this(key, type, value, null);
        }

        public static Op from(String key) {
            MatcherEx m = MatcherEx.match(key, "\\[([0-9])?(\\*|/|->|bksp|oct)?([0-9])?\\]");
            var op = m.get(2);
            var v1 = m.getLong(1);
            var v2 = m.getLong(3);
            return switch (op) {
                case null -> new Op(key, OpType.OP_DIGIT, v1);
                case "*" -> new Op(key, OpType.OP_MUL, v2);
                case "/" -> new Op(key, OpType.OP_DIV, v2);
                case "->" -> new Op(key, OpType.OP_RPL, v2, v1);
                case "bksp" -> new Op(key, OpType.OP_BKSP);
                case "oct" -> new Op(key, OpType.OP_OCT);
                default -> throw new IllegalArgumentException("op: %s".formatted(op));
            };
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Op op = (Op) o;
            return Objects.equals(key, op.key);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(key);
        }

        @Override
        public String toString() {
            return key;
        }
    }

    public long evalOp(long state, Op op) {
        if (op == null) {
            return state;
        }

        return switch (op.type()) {
            case OP_DIGIT -> state == 0 ? op.value() : state * 10 + op.value();
            case OP_BKSP -> state == 0 ? 0 : state / 10;
            case OP_MUL -> state * op.value();
            case OP_DIV -> state / op.value();
            case OP_OCT -> Long.parseLong(Long.toOctalString(state));
            case OP_RPL -> Long.parseLong(
                Long.toString(state)
                    .replaceAll(Long.toString(op.oldValue()), Long.toString(op.value())));
            default -> throw new IllegalArgumentException("op: %s".formatted(op));
        };
    }

    public long evalOps(List<Op> ops) {
        long state = 0;
        for (Op op : ops)
            state = evalOp(state, op);
        return state;
    }

    private List<Op> microwave;

    @Override
    public void processInput(AoCInput input) throws Exception {
        microwave = input.splitToLines(" ")
            .stream()
            .map(Op::from).toList();
    }

    /**
     * Considering just the buttons on the Elves' fancy microwave,
     * what is the sum of every number reachable in at most
     * three button presses?
     */
    @Override
    public Long solvePartOne() throws Exception {
        Set<Long> results = new HashSet<>();
        evalCombinationWithDepth(microwave, 0, null, 3, results);
        log("%s (%s)\n", results.stream().sorted().toList(), results.size());
        long result = results.stream()
            .reduce((a, b) -> a + b)
            .get();
        return result;
    }

    public void evalCombinationWithDepth(List<Op> options, long state, Op op, int depth, Set<Long> results) {

        if (depth < 0)
            return;

        long n = evalOp(state, op);
        results.add(n);

        for (Op nextOp : options) {
            evalCombinationWithDepth(options, n, nextOp, depth - 1, results);
        }
    }

    /**
     * What is the sum of every number reachable in any number of button presses?
     */
    @Override
    public Long solvePartTwo() throws Exception {
        Set<Long> results = new HashSet<>();
        evalCombinationWithMax(microwave, 0, null, Math.powExact(10, 4), results);
        long result = results.stream()
            .reduce((a, b) -> a + b)
            .get();
        return result;
    }

    public void evalCombinationWithMax(List<Op> options, long state, Op op, int max, Set<Long> results) {

        long n = evalOp(state, op);
        if (n >= max)
            return;

        if (results.add(n)) {
            for (Op nextOp : options) {
                evalCombinationWithMax(options, n, nextOp, max, results);
            }
        }
    }
}
