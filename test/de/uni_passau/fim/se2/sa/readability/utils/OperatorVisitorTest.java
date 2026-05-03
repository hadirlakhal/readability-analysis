package de.uni_passau.fim.se2.sa.readability.utils;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class OperatorVisitorTest {

    @Test
    void testAssignmentOperator() {
        String code = "class Test { void m() { int a = 5; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();  
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.ASSIGNMENT));
        assertTrue(ops.get(OperatorVisitor.OperatorType.ASSIGNMENT) > 0);
    }

    @Test
    void testBinaryOperator() {
        String code = "class Test { void m() { int a = b + c; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.BINARY));
        assertTrue(ops.get(OperatorVisitor.OperatorType.BINARY) > 0);
    }

    @Test
    void testUnaryOperator() {
        String code = "class Test { void m() { int a = -b; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.UNARY));
        assertTrue(ops.get(OperatorVisitor.OperatorType.UNARY) > 0);
    }

    @Test
    void testConditionalOperator() {
        String code = "class Test { void m() { int a = b > 0 ? 1 : 2; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.CONDITIONAL));
        assertTrue(ops.get(OperatorVisitor.OperatorType.CONDITIONAL) > 0);
    }

    @Test
    void testTypeComparisonOperator() {
        String code = "class Test { void m() { boolean b = a instanceof String; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.TYPE_COMPARISON));
        assertTrue(ops.get(OperatorVisitor.OperatorType.TYPE_COMPARISON) > 0);
    }

    @Test
    void testVisitAssignExpr() {
        String code = "class Test { void m() { int a; a = 5; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.containsKey(OperatorVisitor.OperatorType.ASSIGNMENT));
        assertTrue(ops.get(OperatorVisitor.OperatorType.ASSIGNMENT) > 0);
    }

    @Test
    void testNestedAssignmentOperator() {
        String code = "class Test { void m() { if (true) { int a = 5; a = 6; } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertEquals(2, ops.get(OperatorVisitor.OperatorType.ASSIGNMENT));
    }

    @Test
    void testMultipleBinaryOperators() {
        String code = "class Test { void m() { int a = 1 + 2 + 3; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertEquals(2, ops.get(OperatorVisitor.OperatorType.BINARY));
    }

    @Test
    void testNestedUnaryOperator() {
        String code = "class Test { void m() { int a = --b; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertTrue(ops.get(OperatorVisitor.OperatorType.UNARY) >= 1);
    }

    @Test
    void testNestedConditionalOperator() {
        String code = "class Test { void m() { int a = true ? (false ? 1 : 2) : 3; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertEquals(2, ops.get(OperatorVisitor.OperatorType.CONDITIONAL));
    }

    @Test
    void testNestedInstanceOfOperator() {
        String code = "class Test { void m() { boolean b = (a instanceof String) && (c instanceof Integer); } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperatorVisitor visitor = new OperatorVisitor();
        cu.accept(visitor, null);
        Map<OperatorVisitor.OperatorType, Integer> ops = visitor.getOperatorsPerMethod();
        assertEquals(2, ops.get(OperatorVisitor.OperatorType.TYPE_COMPARISON));
    }
}
