package de.uni_passau.fim.se2.sa.readability.features;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.body.BodyDeclaration;
import de.uni_passau.fim.se2.sa.readability.utils.OperatorVisitor;
import de.uni_passau.fim.se2.sa.readability.utils.OperandVisitor;

public class HalsteadVolumeFeature extends FeatureMetric {

    /**
     * Computes the Halstead Volume metric based on the given code snippet.
     *
     * @return Halstead Volume of the given code snippet.
     */
    @Override
    public double computeMetric(String codeSnippet) {
        try {
            JavaParser parser = new JavaParser();
            BodyDeclaration<?> body = parser.parseBodyDeclaration(codeSnippet)
                .getResult()
                .orElseThrow(() -> new IllegalArgumentException("Invalid code snippet for BodyDeclaration"));
            OperatorVisitor operatorVisitor = new OperatorVisitor();
            body.accept(operatorVisitor, null);
            int N1 = 0;
            int n1 = 0;
            for (Integer count : operatorVisitor.getOperatorsPerMethod().values()) {
                if (count > 0) n1++;
                N1 += count;
            }
            OperandVisitor operandVisitor = new OperandVisitor();
            body.accept(operandVisitor, null);
            int N2 = 0;
            int n2 = operandVisitor.getOperandsPerMethod().size();
            for (Integer count : operandVisitor.getOperandsPerMethod().values()) {
                N2 += count;
            }
            int N = N1 + N2;
            int n = n1 + n2;
            if (n == 0) return 0.0;
            double volume = N * (Math.log(n) / Math.log(2));
            return volume;
        } catch (Exception e) {
            return 0.0;
        }
    }
    @Override
    public String getIdentifier() {
        return "HalsteadVolume";
    }
}
