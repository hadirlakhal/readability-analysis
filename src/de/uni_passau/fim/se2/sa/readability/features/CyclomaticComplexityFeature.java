package de.uni_passau.fim.se2.sa.readability.features;

import com.github.javaparser.ast.body.BodyDeclaration;
import de.uni_passau.fim.se2.sa.readability.utils.CyclomaticComplexityVisitor;
import de.uni_passau.fim.se2.sa.readability.utils.Parser;

public class CyclomaticComplexityFeature extends FeatureMetric {

    /**
     * Computes the cyclomatic complexity metric based on the given code snippet.
     *
     * @return Cyclomatic complexity of the given code snippet.
     */
    @Override
    public double computeMetric(String codeSnippet) {
        try {
            BodyDeclaration<?> body = Parser.parseJavaSnippet(codeSnippet);
            CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
            body.accept(visitor, null);
            int complexity = visitor.getComplexity();
            return Math.max(1, complexity);
        } catch (Exception e) {
            return 1.0;
        }
    }

    @Override
    public String getIdentifier() {
        return "CyclomaticComplexity";
    }
}