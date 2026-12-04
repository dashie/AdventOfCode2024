package adventofcode.y2026;

import adventofcode.commons.AbstractProblemTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Problem04Test extends AbstractProblemTest<Long> {

    public Problem04Test() {
        super(Problem04.class);
    }

    @Test
    public void testSample() throws Exception {
        Problem04 p = _newProblemInstance();
        Assertions.assertEquals(3, p.evalPatternLength("rgbrgbrgbr"));
        Assertions.assertEquals(2, p.evalPatternLength("?rv"));
        Assertions.assertEquals(5, p.evalPatternLength("o??v???y"));
        Assertions.assertEquals(4, p.evalPatternLength("??bg?v??"));
        Assertions.assertEquals(1, p.evalPatternLength("??b?????"));
        Assertions.assertEquals(1, p.evalPatternLength("???"));
    }

    @Test
    public void testProblem() throws Exception {
        _testProblem(7893L, 1995L);
    }
}
