package de.uni_passau.fim.se2.sa.readability.features;

public class NumberLinesFeature extends FeatureMetric {

    /**
     * Computes the number of lines of the given code snippet.
     * This includes all lines, even if they are comments or empty.
     *
     * @return the total number of lines
     */
    @Override
    public double computeMetric(String codeSnippet) {
        if (codeSnippet == null || codeSnippet.isEmpty()) {
            return 0;
        }
        String[] lines = codeSnippet.split("\\r?\\n");
        return lines.length;
    }
    @Override
    public String getIdentifier() {
        return "NumberLines";
    }
}
