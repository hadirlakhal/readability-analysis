package de.uni_passau.fim.se2.sa.readability.utils;

import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;

import java.util.HashMap;
import java.util.Map;
public class OperandVisitor extends VoidVisitorAdapter<Void> {

    /**
     * Maps operand names to the number of their occurrences in the given code snippet.
     */
    private final Map<String, Integer> operandsPerMethod;

    public OperandVisitor() {
        operandsPerMethod = new HashMap<>();
    }
    @Override
    public void visit(SimpleName n, Void arg) {
        incrementOperand(n.getIdentifier());
        super.visit(n, arg);
    }
    @Override
    public void visit(IntegerLiteralExpr n, Void arg) {
        incrementOperand(String.valueOf(n.getValue()));
        super.visit(n, arg);
    }
    @Override
    public void visit(StringLiteralExpr n, Void arg) {
        if (n.getValue().equalsIgnoreCase("null")) {
            incrementOperand("null");
        } else {
            incrementOperand(String.valueOf(n.getValue()));
        }
        super.visit(n, arg);
    }
    @Override
    public void visit(CharLiteralExpr n, Void arg) {
        incrementOperand(n.getValue());
        super.visit(n, arg);
    }
    @Override
    public void visit(BooleanLiteralExpr n, Void arg) {
        incrementOperand(String.valueOf(n.getValue()));
        super.visit(n, arg);
    }
    @Override
    public void visit(DoubleLiteralExpr n, Void arg) {
        incrementOperand(n.getValue());
        super.visit(n, arg);
    }
    @Override
    public void visit(LongLiteralExpr n, Void arg) {
        incrementOperand(n.getValue());
        super.visit(n, arg);
    }
    @Override
    public void visit(NullLiteralExpr n, Void arg) {
        incrementOperand("null");
        super.visit(n, arg);
    }
    private void incrementOperand(String name) {
        operandsPerMethod.put(name, operandsPerMethod.getOrDefault(name, 0) + 1);
    }
    public Map<String, Integer> getOperandsPerMethod() {
        return operandsPerMethod;
    }
}
