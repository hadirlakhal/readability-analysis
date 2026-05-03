package de.uni_passau.fim.se2.sa.readability.features;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberLinesFeatureTest {

    @Test
    void testMultipleLines() {
        NumberLinesFeature feature = new NumberLinesFeature();
        String code = "int a = 0;\nint b = 1;\n// comment\n";
        assertEquals(3, feature.computeMetric(code));
    }

    @Test
    void testEmptyString() {
        NumberLinesFeature feature = new NumberLinesFeature();
        String code = "";
        assertEquals(0, feature.computeMetric(code));
    }

    @Test
    void testSingleLine() {
        NumberLinesFeature feature = new NumberLinesFeature();
        String code = "line1";
        assertEquals(1, feature.computeMetric(code));
    }
    @Test
    void testWindowsLineEndings() {
        NumberLinesFeature feature = new NumberLinesFeature();
        String code = "a\r\nb\r\nc\r\n";
        assertEquals(3, feature.computeMetric(code));
    }

    @Test
    void testNullInput() {
        NumberLinesFeature feature = new NumberLinesFeature();
        assertEquals(0, feature.computeMetric(null));
    }

    @Test
    void testTrailingNewline() {
        NumberLinesFeature feature = new NumberLinesFeature();
        String code = "a\n";
        assertEquals(1, feature.computeMetric(code));
    }

    @Test
    void testGetIdentifier() {
        NumberLinesFeature feature = new NumberLinesFeature();
        assertEquals("NumberLines", feature.getIdentifier());
    }
}
