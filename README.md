# Refactoring Assistant

A smart Java refactoring assistant that leverages the power of JavaParser to analyze, suggest, and apply code refactorings automatically or interactively.

## Overview

Refactoring Assistant is a developer tool designed to improve Java code quality by detecting common code smells and anti-patterns, then suggesting (or automatically applying) appropriate refactorings. It uses the JavaParser library to parse Java source code, traverse abstract syntax trees (ASTs), and perform safe structural transformations.

Currently, it supports basic analysis and refactoring operations, with an extensible architecture to add new rule-based refactorings.

## Features

- **AST-based analysis** – Parses Java files into an Abstract Syntax Tree using JavaParser.
- **Code smell detection** – Identifies long methods, large classes, duplicate code blocks, and more.
- **Automated refactorings** – Apply common refactorings such as:
    - Extract Method
    - Rename Variable/Method/Class
    - Inline Temp
    - Move Method
- **Interactive mode** – Review suggested changes before applying them.
- **Maven integration** – Runs as a standalone tool or as a Maven plugin.

## Tech Stack

- Java 24
- Maven
- JavaParser Core (3.25.10)

## Getting Started

### Prerequisites

- JDK 24 or later
- Maven 3.8+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Chattanya28/Refactoring-Assistant.git
   cd Refactoring-Assistant/RefactoringAssistant
