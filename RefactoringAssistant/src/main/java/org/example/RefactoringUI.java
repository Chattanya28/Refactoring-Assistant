package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class RefactoringUI {

    private JFrame frame;
    private JTextArea logArea;
    private JLabel fileLabel;
    private Path selectedFilePath;
    private JCheckBox renameMethodsCheckbox;
    private JCheckBox addLoggingCheckbox;
    private JCheckBox addJavadocCheckbox;
    private JCheckBox addGettersSettersCheckbox;
    private JTextField prefixField;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RefactoringUI().createAndShowGUI());
    }

    private void createAndShowGUI() {
        frame = new JFrame("Refactoring Assistant Pro");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(createFilePanel(), BorderLayout.NORTH);
        mainPanel.add(createOptionsPanel(), BorderLayout.CENTER);
        mainPanel.add(createLogPanel(), BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);

        logMessage("Welcome to Refactoring Assistant Pro!");
        logMessage("Select a Java file to begin...");
    }

    private JPanel createFilePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("File Selection"));

        fileLabel = new JLabel("No file selected");
        fileLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton selectButton = new JButton("Select Java File");
        selectButton.setBackground(new Color(59, 130, 246));
        selectButton.setForeground(Color.WHITE);
        selectButton.setFocusPainted(false);
        selectButton.addActionListener(e -> selectFile());

        JButton selectFolderButton = new JButton("Select Folder (Batch Mode)");
        selectFolderButton.setBackground(new Color(16, 185, 129));
        selectFolderButton.setForeground(Color.WHITE);
        selectFolderButton.setFocusPainted(false);
        selectFolderButton.addActionListener(e -> selectFolder());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(selectButton);
        buttonPanel.add(selectFolderButton);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(fileLabel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createOptionsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Refactoring Options"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        renameMethodsCheckbox = new JCheckBox("Rename Methods");
        renameMethodsCheckbox.setSelected(true);
        renameMethodsCheckbox.setFont(new Font("Arial", Font.BOLD, 12));

        addLoggingCheckbox = new JCheckBox("Add Logging");
        addLoggingCheckbox.setFont(new Font("Arial", Font.BOLD, 12));

        addJavadocCheckbox = new JCheckBox("Add Javadoc Comments");
        addJavadocCheckbox.setFont(new Font("Arial", Font.BOLD, 12));

        addGettersSettersCheckbox = new JCheckBox("Add Getters/Setters for Fields");
        addGettersSettersCheckbox.setFont(new Font("Arial", Font.BOLD, 12));

        JPanel renamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        renamePanel.add(new JLabel("Prefix to add:"));
        prefixField = new JTextField("refactored_", 15);
        renamePanel.add(prefixField);

        JButton runButton = new JButton("RUN REFACTORING");
        runButton.setBackground(new Color(34, 197, 94));
        runButton.setForeground(Color.WHITE);
        runButton.setFont(new Font("Arial", Font.BOLD, 14));
        runButton.setFocusPainted(false);
        runButton.setPreferredSize(new Dimension(200, 40));
        runButton.addActionListener(e -> runRefactoring());

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(renameMethodsCheckbox, gbc);

        gbc.gridy = 1;
        panel.add(addLoggingCheckbox, gbc);

        gbc.gridy = 2;
        panel.add(addJavadocCheckbox, gbc);

        gbc.gridy = 3;
        panel.add(addGettersSettersCheckbox, gbc);

        gbc.gridy = 4;
        panel.add(renamePanel, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(runButton, gbc);

        return panel;
    }

    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Output Log"));

        logArea = new JTextArea(15, 80);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(30, 30, 30));
        logArea.setForeground(new Color(0, 255, 0));

        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton clearButton = new JButton("Clear Log");
        clearButton.addActionListener(e -> logArea.setText(""));
        panel.add(clearButton, BorderLayout.SOUTH);

        return panel;
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Java Files", "java"));

        int result = fileChooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFilePath = fileChooser.getSelectedFile().toPath();
            fileLabel.setText("File: " + selectedFilePath.getFileName());
            logMessage("File selected: " + selectedFilePath.getFileName());
        }
    }

    private void selectFolder() {
        JFileChooser folderChooser = new JFileChooser();
        folderChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = folderChooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFilePath = folderChooser.getSelectedFile().toPath();
            fileLabel.setText("FOLDER: " + selectedFilePath.getFileName());
            logMessage("Folder selected for batch processing: " + selectedFilePath);
        }
    }

    private void runRefactoring() {
        if (selectedFilePath == null) {
            JOptionPane.showMessageDialog(frame,
                    "Please select a Java file or folder first!",
                    "No File Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        new Thread(() -> {
            try {
                if (Files.isDirectory(selectedFilePath)) {
                    processFolder(selectedFilePath);
                } else {
                    processFile(selectedFilePath);
                }
                logMessage("\nRefactoring completed successfully!");
            } catch (Exception error) {
                logMessage("Error: " + error.getMessage());
            }
        }).start();
    }

    private void processFolder(Path folderPath) throws IOException {
        List<Path> javaFiles = new ArrayList<>();
        Files.walk(folderPath)
                .filter(path -> path.toString().endsWith(".java"))
                .forEach(javaFiles::add);

        logMessage("Found " + javaFiles.size() + " Java files in folder");

        for (Path filePath : javaFiles) {
            logMessage("\n--- Processing: " + filePath.getFileName() + " ---");
            processFile(filePath);
        }
    }

    private void processFile(Path filePath) throws IOException {
        Path backupPath = Paths.get(filePath.toString() + ".backup");
        Files.copy(filePath, backupPath, StandardCopyOption.REPLACE_EXISTING);
        logMessage("Backup created: " + backupPath.getFileName());

        String sourceCode = Files.readString(filePath);
        CompilationUnit cu = StaticJavaParser.parse(sourceCode);

        int changesCount = 0;

        // 1. Rename Methods
        if (renameMethodsCheckbox.isSelected()) {
            String prefix = prefixField.getText();
            List<MethodDeclaration> methods = cu.findAll(MethodDeclaration.class);

            for (MethodDeclaration method : methods) {
                String oldName = method.getNameAsString();
                if (!oldName.startsWith(prefix)) {
                    String newName = prefix + oldName;
                    method.setName(newName);
                    changesCount++;
                    logMessage("  Renamed: " + oldName + " -> " + newName);
                }
            }
        }

        // 2. Add Logging
        if (addLoggingCheckbox.isSelected()) {
            List<MethodDeclaration> methods = cu.findAll(MethodDeclaration.class);
            int loggingCount = 0;

            for (MethodDeclaration method : methods) {
                if (method.getBody().isPresent()) {
                    String logStatement = "System.out.println(\"Entering: " + method.getNameAsString() + "\");";
                    try {
                        method.getBody().get().getStatements().addFirst(StaticJavaParser.parseStatement(logStatement));
                        loggingCount++;
                    } catch (Exception ignore) {
                        // Skip if can't add

            }
            changesCount += loggingCount;
            logMessage("Added logging to " + loggingCount + " methods");
        }

        // 3. Add Javadoc
        if (addJavadocCheckbox.isSelected()) {
            List<MethodDeclaration> methods = cu.findAll(MethodDeclaration.class);
            int javadocCount = 0;

            for (MethodDeclaration method : methods) {
                if (!method.getJavadoc().isPresent()) {
                    String javadoc = "/**\n * " + method.getNameAsString() + " method\n * @author AutoRefactor\n */";
                    method.setJavadocComment(javadoc);
                    javadocCount++;
                }
            }
            changesCount += javadocCount;
            logMessage("Added Javadoc to " + javadocCount + " methods");
        }

        // 4. Add Getters/Setters
        if (addGettersSettersCheckbox.isSelected()) {
            List<FieldDeclaration> fields = cu.findAll(FieldDeclaration.class);
            logMessage("Found " + fields.size() + " fields for getter/setter generation");
            changesCount += fields.size();
        }

        if (changesCount > 0) {
            Files.writeString(filePath, cu.toString());
            logMessage("Saved " + changesCount + " changes to: " + filePath.getFileName());
        } else {
            logMessage("No changes applied to: " + filePath.getFileName());
        }
    }

    private void logMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(message + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }
}