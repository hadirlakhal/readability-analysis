package de.uni_passau.fim.se2.sa.readability.features;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CyclomaticComplexityFeatureTest {

    @Test
    void testSimpleMethod() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        String code = "void m() { int a = 0; }";
        assertEquals(1.0, feature.computeMetric(code), 0.0001);
    }

    @Test
    void testIfStatement() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        String code = "void m() { if (a > 0) { a++; } }";
        assertEquals(2.0, feature.computeMetric(code), 0.0001);
    }

    @Test
    void testMultipleBranches() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        String code = "void m() { if (a > 0) { a++; } else if (a < 0) { a--; } else { a = 0; } }";
        assertEquals(3.0, feature.computeMetric(code), 0.0001);
    }

    @Test
    void testTryCatch() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        String code = "void m() { try { int a = 0; } catch(Exception e) { e.printStackTrace(); } }";
        assertEquals(2.0, feature.computeMetric(code), 0.0001);
    }

    @Test
    void testEmptyString() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        String code = "";
        assertEquals(1.0, feature.computeMetric(code), 0.0001);
    }

    @Test
    void testNullInput() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        assertEquals(1.0, feature.computeMetric(null), 0.0001);
    }

    @Test
    void testGetIdentifier() {
        CyclomaticComplexityFeature feature = new CyclomaticComplexityFeature();
        assertEquals("CyclomaticComplexity", feature.getIdentifier());
    }
}
