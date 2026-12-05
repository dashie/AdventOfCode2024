package adventofcode.y2026;

import adventofcode.commons.AbstractProblemTest;
import org.junit.jupiter.api.Test;

public class Problem05Test extends AbstractProblemTest<Long> {

    public Problem05Test() {
        super(Problem05.class);
    }

    @Test
    public void testProblem() throws Exception {
        _testProblem(23972L, 41361389L);
    }
}
