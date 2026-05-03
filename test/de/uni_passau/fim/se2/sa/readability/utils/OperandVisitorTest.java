package de.uni_passau.fim.se2.sa.readability.utils;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;

import java_cup.parser;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class OperandVisitorTest {

    @Test
    void testSimpleNameOperands() {
        String code = "class Test { void m() { int a = b + c; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("a"));
        assertTrue(operands.containsKey("b"));
        assertTrue(operands.containsKey("c"));
    }

    @Test
    void testIntegerLiteralOperand() {
        String code = "class Test { void m() { int x = 42; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("42"));
    }

    @Test
    void testStringLiteralOperand() {
        String code = "class Test { void m() { String s = \"hello\"; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("hello"));
    }

    @Test
    void testCharLiteralOperand() {
        String code = "class Test { void m() { char c = 'x'; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("x"));
    }

    @Test
    void testBooleanLiteralOperand() {
        String code = "class Test { void m() { boolean b = true; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("true"));
    }

    @Test
    void testDoubleLiteralOperand() {
        String code = "class Test { void m() { double d = 3.14; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("3.14"));
    }

    @Test
    void testLongLiteralOperand() {
        String code = "class Test { void m() { long l = 123L; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();        
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("123L"));
    }

    @Test
    void testNullLiteralOperand() {
        String code = "class Test { void m() { Object o = null; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();       
         OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("null"));
    }

    @Test
    void testStringLiteralNullIsCountedAsNullOperand() {
        String code = "class Test { void m() { String s = \"null\"; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        OperandVisitor visitor = new OperandVisitor();
        cu.accept(visitor, null);
        Map<String, Integer> operands = visitor.getOperandsPerMethod();
        assertTrue(operands.containsKey("null"));
    }
}
