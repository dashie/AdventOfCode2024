package adventofcode.y2026;

import adventofcode.commons.AbstractProblemTest;
import org.junit.jupiter.api.Test;

public class Problem03Test extends AbstractProblemTest<Long> {

    public Problem03Test() {
        super(Problem03.class);
    }

    @Test
    public void testProblem() throws Exception {
        _testProblem(366L, 1696L);
    }
}
