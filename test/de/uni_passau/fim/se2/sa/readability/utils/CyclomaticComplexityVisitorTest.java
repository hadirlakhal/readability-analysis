package de.uni_passau.fim.se2.sa.readability.utils;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CyclomaticComplexityVisitorTest {

    @Test
    void testIfStatement() {
        String code = "class Test { void m() { if (a > 0) { a++; } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();   
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(2, visitor.getComplexity());
    }

    @Test
    void testForAndWhileStatements() {
        String code = "class Test { void m() { for(int i=0;i<10;i++){} while(true){} } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testDoWhileAndForEach() {
        String code = "class Test { void m() { do{}while(false); for(String s: list){} } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();           
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testCatchClause() {
        String code = "class Test { void m() { try { int a = 0; } catch(Exception e) { e.printStackTrace(); } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();           
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(2, visitor.getComplexity());
    }

    @Test
    void testConditionalExpr() {
        String code = "class Test { void m() { int x = (a > 0) ? 1 : 2; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();           
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(2, visitor.getComplexity());
    }

    @Test
    void testLogicalAndOr() {
        String code = "class Test { void m() { if (a > 0 && b > 0 || c > 0) {} } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(4, visitor.getComplexity());
    }

    @Test
    void testSwitchEntry() {
        String code = "class Test { void m() { switch(x) { case 1: break; case 2: break; default: break; } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();          
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedIfStatements() {
        String code = "class Test { void m() { if (a > 0) { if (b > 0) { int x = 1; } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedForAndIfStatements() {
        String code = "class Test { void m() { for(int i=0;i<10;i++) { if (i % 2 == 0) { } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedDoWhile() {
        String code = "class Test { void m() { do { while(false){} } while(false); } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedWhileInIf() {
        String code = "class Test { void m() { if (a > 0) { while (b > 0) { } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedForEachInFor() {
        String code = "class Test { void m() { for(int i=0;i<10;i++) { for(String s: list){} } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedConditionalExpr() {
        String code = "class Test { void m() { int x = (a > 0) ? ((b > 0) ? 1 : 2) : 3; } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testNestedSwitchInWhile() {
        String code = "class Test { void m() { while(true) { switch(x) { case 1: break; case 2: break; } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(4, visitor.getComplexity());
    }

    @Test
    void testNestedCatchInTry() {
        String code = "class Test { void m() { try { try { int a = 0; } catch(Exception e) { } } catch(Exception e) { } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testCatchClauseWithNestedIf() {
        String code = "class Test { void m() { try { int a = 0; } catch(Exception e) { if (a > 0) { a++; } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testForEachWithNestedWhile() {
        String code = "class Test { void m() { for(String s: list) { while(a > 0) { a--; } } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }

    @Test
    void testSwitchEntryWithNestedIf() {
        String code = "class Test { void m() { switch(x) { case 1: if(a>0){} break; default: break; } } }";
        JavaParser parser = new JavaParser();
        CompilationUnit cu = parser.parse(code).getResult().get();
        CyclomaticComplexityVisitor visitor = new CyclomaticComplexityVisitor();
        cu.accept(visitor, null);
        assertEquals(3, visitor.getComplexity());
    }
}
