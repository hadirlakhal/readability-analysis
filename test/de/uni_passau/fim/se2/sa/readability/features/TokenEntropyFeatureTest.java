package de.uni_passau.fim.se2.sa.readability.features;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TokenEntropyFeatureTest {

    @Test
    void simpleTokens() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "int a = 1;";
        double entropy = feature.computeMetric(code);
        assertTrue(entropy > 0.0);
    }

    @Test
    void emptyString() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "";
        assertEquals(0.0, feature.computeMetric(code));
    }

    @Test
    void nullInput() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        assertEquals(0.0, feature.computeMetric(null));
    }

    @Test
    void whitespaceOnly() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "    ";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void identifierCheck() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        assertEquals("TokenEntropy", feature.getIdentifier());
    }

    @Test
    void singleToken() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "a";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void repeatedToken() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "a a a a";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void commentOnly() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "// just a comment";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void uniqueTokens() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "a b c d";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void invalidCode() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "not java code";
        double entropy = feature.computeMetric(code);
        assertEquals(0.0, entropy, 0.0001);
    }

    @Test
    void complexMethod() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "public void foo(int x) { int y = x * 2 + 3; if (y > 5) { y--; } }";
        double entropy = feature.computeMetric(code);
        assertTrue(entropy > 0.0);
    }

    @Test
    void mathOperations() {
        TokenEntropyFeature feature = new TokenEntropyFeature();
        String code = "int x = 1 + 2 + 3 + 4;";
        double entropy = feature.computeMetric(code);
        assertTrue(entropy > 0.0);
    }

    
}