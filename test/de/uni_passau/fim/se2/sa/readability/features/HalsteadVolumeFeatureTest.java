package de.uni_passau.fim.se2.sa.readability.features;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HalsteadVolumeFeatureTest {

    @Test
    void testSimpleAssignment() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "int a = 1;";
        double volume = feature.computeMetric(code);
        assertTrue(volume > 0.0, "Volume should be positive for a simple assignment");
    }

    @Test
    void testEmptyString() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        assertEquals(0.0, feature.computeMetric(""), "Empty code should have zero volume");
    }

    @Test
    void testComplexExpression() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "int x = (a + b) * c - d / e;";
        double volume = feature.computeMetric(code);
        assertTrue(volume > 0.0, "Volume should be positive for a complex expression");
    }

    @Test
    void testGetIdentifier() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        assertEquals("HalsteadVolume", feature.getIdentifier(), "Identifier should match class name");
    }

    @Test
    void testInvalidCodeReturnsZero() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "this is not java code";
        assertEquals(0.0, feature.computeMetric(code), "Invalid code should return zero volume");
    }

    @Test
    void testOnlyOperator() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = ";";
        assertEquals(0.0, feature.computeMetric(code), "Only an operator should result in zero volume");
    }

    @Test
    void testOnlyOperand() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "int a;";
        double volume = feature.computeMetric(code);
        assertTrue(volume > 0.0, "Only an operand should still result in positive volume");
    }

    @Test
    void testMultipleOperatorsBranch() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "int a = 1 + 2 * 3;";
        double volume = feature.computeMetric(code);
        assertTrue(volume > 0.0, "Multiple operators should increase the volume");
    }

    @Test
    void testZeroOperatorCountBranch() {
        HalsteadVolumeFeature feature = new HalsteadVolumeFeature();
        String code = "{}";
        double volume = feature.computeMetric(code);
        assertEquals(0.0, volume, "No operators or operands should result in zero volume");
    }
}
