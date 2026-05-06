package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RefactoringTool {
    public static void main(String[] args) throws Exception {
        // Path to the file we want to refactor
        Path filePath = Paths.get("src/main/java/org/example/SampleCode.java");

        System.out.println("📁 Reading file: " + filePath);

        // Read the file
        String sourceCode = Files.readString(filePath);

        // Parse the code
        CompilationUnit cu = StaticJavaParser.parse(sourceCode);

        // Find all methods and rename them
        System.out.println("\n🔧 Refactoring in progress...");

        cu.findAll(MethodDeclaration.class).forEach(method -> {
            String oldName = method.getNameAsString();
            String newName = "refactored_" + oldName;
            method.setName(newName);
            System.out.println("  Renamed: " + oldName + " → " + newName);
        });

        // Save the modified code back to file
        Files.writeString(filePath, cu.toString());

        System.out.println("\n✅ Refactoring complete! Check SampleCode.java");
    }
}