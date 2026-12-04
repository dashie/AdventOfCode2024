package adventofcode.y2026;

import adventofcode.commons.AbstractProblemTest;
import org.junit.jupiter.api.Test;

public class Problem01Test extends AbstractProblemTest<Long> {

    public Problem01Test() {
        super(Problem01.class);
    }

    @Test
    public void testProblem() throws Exception {
        _testProblem(689672100L, 157068288L);
    }
}
