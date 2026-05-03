# Readability Analysis

A Java-based software analysis tool that evaluates code readability using machine learning classification and code quality metrics.

## Overview

This project analyzes Java code snippets to assess readability by extracting various code metrics and using a trained machine learning classifier to predict readability levels. The analysis pipeline consists of preprocessing steps to compute software metrics and a classification stage using Weka's logistic regression model trained with 10-fold cross-validation.

## Key Features

- **Preprocessing**: Extracts code metrics from Java snippets
  - Cyclomatic Complexity: Measures code complexity
  - Halstead Volume: Quantifies program length and difficulty
  - Token Entropy: Analyzes code token distribution
  - Line Count: Tracks code length metrics
  - Additional code quality features

- **Classification**: Machine learning-based readability prediction
  - Trains and evaluates models using Weka's logistic classifier
  - 10-fold cross-validation for robust evaluation
  - Feature-based classification of readability levels

- **Feature Extraction**: Analyzes Java code structure using JavaParser AST analysis

## Project Structure

```
├── src/
│   └── de/uni_passau/fim/se2/sa/readability/
│       ├── features/                    # Code metric extractors
│       ├── utils/                       # Utility classes for analysis
│       │   ├── Preprocess.java
│       │   ├── Classify.java
│       │   └── ...
│       └── subcommands/                 # CLI command implementations
├── test/                                # Unit tests
├── resources/                           # Test data and code snippets
│   └── snippets/                        # Java code snippets for analysis
├── pom.xml                              # Maven configuration
└── README.md                            # This file
```

## Technology Stack

**Language**: Java 21

**Build Tool**: Maven

**Key Dependencies**:
- JavaParser 3.25.2 - Java AST parsing and analysis
- Weka 3.8.6 - Machine learning framework
- Google Guava 33.1.0 - Utilities and data structures
- PicoCLI 4.7.5 - Command-line interface
- JUnit 5 - Testing framework

## Building the Project

### Prerequisites

- Java 21 or later
- Maven 3.6+

### Build Command

```bash
mvn clean package
```

## Running Tests

```bash
mvn test
```

## Usage

The tool provides two main subcommands for code readability analysis:

### Preprocess
Extracts features from Java code snippets and generates a CSV file:
```bash
java -jar target/Readability-Analysis-1.0.jar preprocess -s <source_dir> -o <output_csv> -t <truth_file>
```

### Classify
Trains and evaluates a classifier on the generated dataset:
```bash
java -jar target/Readability-Analysis-1.0.jar classify -d <dataset_csv>
```

## Note

This project is part of the Software Engineering II course at University of Passau, Department of Software Engineering II.
