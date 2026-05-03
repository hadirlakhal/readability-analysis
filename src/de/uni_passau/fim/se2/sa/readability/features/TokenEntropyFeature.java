package de.uni_passau.fim.se2.sa.readability.features;

import de.uni_passau.fim.se2.sa.readability.utils.Parser;
import com.github.javaparser.TokenRange;
import com.github.javaparser.JavaToken;
import com.github.javaparser.ast.body.BodyDeclaration;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

public class TokenEntropyFeature extends FeatureMetric {

    /**
     * Computes the entropy metric based on the tokens of the given code snippet.
     * Since we are interested in the readability of code as perceived by a human, tokens also include whitespaces and the like.
     *
     * @return token entropy of the given code snippet.
     */
    @Override
    public double computeMetric(String codeSnippet) {
        
        if (codeSnippet == null || codeSnippet.isEmpty()) {
            return 0.0;
        }
        try {
            BodyDeclaration<?> body = Parser.parseJavaSnippet(codeSnippet);
            if (!body.getTokenRange().isPresent()) {
                return 0.0;
            }
            TokenRange tokenRange = body.getTokenRange().get();
            Map<String, Integer> tokenCountMap = new HashMap<>();
            int totalTokens = 0;
            for (JavaToken token : tokenRange) {
                String text = token.getText();
                tokenCountMap.put(text, tokenCountMap.getOrDefault(text, 0) + 1);
                totalTokens++;
            }
            double entropy = 0.0;
            for (int count : tokenCountMap.values()) {
                double p = (double) count / totalTokens;
                entropy -= p * (Math.log(p) / Math.log(2));
            }
            return entropy;
        } catch (Exception e) {
            return 0.0;
        }
    }

    @Override
    public String getIdentifier() {
        return "TokenEntropy";
    }
}
