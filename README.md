# Class Grade Manager

A Java console application for managing student grades with comprehensive statistics and analysis features.

## Description

This project provides a complete grade management system for classroom use. Teachers can input student information, manage grades, and analyze performance data using arrays and statistical calculations.

## Features

- Dynamic student and grade management
- Individual student statistics (min, max, average, range)
- Class-wide statistics and analysis
- Student ranking system
- Best and worst performing student identification
- Grade addition functionality
- Array-based data storage and manipulation
- Comprehensive statistical calculations

## Core Functionality

- **Student Management**: Add multiple students with variable grade counts
- **Grade Storage**: Dynamic arrays for flexible grade management
- **Statistics**: Min, max, average, and range calculations
- **Search**: Find specific students by name
- **Ranking**: Sort students by performance
- **Data Analysis**: Class-wide performance metrics

## Array Usage

- `String[] studentNames`: Stores student names
- `double[][] studentGrades`: 2D array for grade storage
- Dynamic array resizing for adding new grades

## Requirements

- Java 8 or higher
- Command line interface

## How to Run

1. Compile the Java file:
   ```
   javac *.java
   ```

2. Run the application:
   ```
   java Main
   ```

3. Follow the prompts to add students and grades, then use the menu system.

## Menu Options

1. Display all students and grades
2. Display specific student statistics
3. Display class statistics
4. Find best student
5. Find worst student
6. Add grade to student
7. Display class ranking
0. Exit

## Usage Example

```
Welcome to Class Grade Manager
How many students in the class? 3
Enter name for student 1: Alice
How many grades for Alice? 3
Enter grades for Alice (0-20):
Grade 1: 18
Grade 2: 16
Grade 3: 19
```

## Author

Nadir AMMI SAID

Created as a learning project to practice Java programming fundamentals including arrays, loops, method creation, and data analysis.
