package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;

public class Main {
    public static void main(String[] args) {
        // Sample Java code to analyze
        String code = """
            class Calculator {
                int add(int a, int b) {
                    return a + b;
                }
                
                int multiply(int a, int b) {
                    return a * b;
                }
            }
            """;

        // Parse the code
        CompilationUnit cu = StaticJavaParser.parse(code);

        // Find all methods
        int methodCount = cu.findAll(MethodDeclaration.class).size();

        System.out.println("JavaParser Analysis Result:");
        System.out.println("Found " + methodCount + " methods in the code");

        // Print each method name
        System.out.println("\n Method names:");
        cu.findAll(MethodDeclaration.class).forEach(method -> {
            System.out.println(" - " + method.getName());
        });
    }
}