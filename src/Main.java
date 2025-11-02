import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Class Grade Manager");

        System.out.print("How many students in the class? ");
        int numberOfStudents = scanner.nextInt();

        String[] studentNames = new String[numberOfStudents];
        double[][] studentGrades = new double[numberOfStudents][];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            studentNames[i] = scanner.next();

            System.out.print("How many grades for " + studentNames[i] + "? ");
            int numberOfGrades = scanner.nextInt();

            studentGrades[i] = new double[numberOfGrades];

            System.out.println("Enter grades for " + studentNames[i] + " (0-20):");
            for (int j = 0; j < numberOfGrades; j++) {
                System.out.print("Grade " + (j + 1) + ": ");
                studentGrades[i][j] = scanner.nextDouble();
            }
            System.out.println();
        }

        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayAllStudents(studentNames, studentGrades);
                    break;
                case 2:
                    displayStudentStats(studentNames, studentGrades, scanner);
                    break;
                case 3:
                    displayClassStats(studentNames, studentGrades);
                    break;
                case 4:
                    findTopStudent(studentNames, studentGrades);
                    break;
                case 5:
                    findWorstStudent(studentNames, studentGrades);
                    break;
                case 6:
                    addGradeToStudent(studentNames, studentGrades, scanner);
                    break;
                case 7:
                    displayClassRanking(studentNames, studentGrades);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println();
            }
        }

        scanner.close();
    }

    static void showMenu() {
        System.out.println("\n--- Grade Manager Menu ---");
        System.out.println("1. Display all students and grades");
        System.out.println("2. Display specific student statistics");
        System.out.println("3. Display class statistics");
        System.out.println("4. Find best student");
        System.out.println("5. Find worst student");
        System.out.println("6. Add grade to student");
        System.out.println("7. Display class ranking");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    static void displayAllStudents(String[] names, double[][] grades) {
        System.out.println("\n--- All Students and Grades ---");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + ": ");
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j]);
                if (j < grades[i].length - 1) {
                    System.out.print(", ");
                }
            }
            double average = calculateAverage(grades[i]);
            System.out.println(" | Average: " + String.format("%.2f", average));
        }
    }

    static void displayStudentStats(String[] names, double[][] grades, Scanner scanner) {
        System.out.print("Enter student name: ");
        String searchName = scanner.next();

        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(searchName)) {
                System.out.println("\n--- " + names[i] + " Statistics ---");
                System.out.print("Grades: ");
                for (int j = 0; j < grades[i].length; j++) {
                    System.out.print(grades[i][j]);
                    if (j < grades[i].length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();

                double average = calculateAverage(grades[i]);
                double min = findMin(grades[i]);
                double max = findMax(grades[i]);

                System.out.println("Number of grades: " + grades[i].length);
                System.out.println("Average: " + String.format("%.2f", average));
                System.out.println("Highest grade: " + max);
                System.out.println("Lowest grade: " + min);
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void displayClassStats(String[] names, double[][] grades) {
        System.out.println("\n--- Class Statistics ---");

        double totalSum = 0;
        int totalGrades = 0;
        double classMin = Double.MAX_VALUE;
        double classMax = Double.MIN_VALUE;

        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                totalSum += grades[i][j];
                totalGrades++;

                if (grades[i][j] < classMin) {
                    classMin = grades[i][j];
                }
                if (grades[i][j] > classMax) {
                    classMax = grades[i][j];
                }
            }
        }

        double classAverage = totalSum / totalGrades;

        System.out.println("Total students: " + names.length);
        System.out.println("Total grades: " + totalGrades);
        System.out.println("Class average: " + String.format("%.2f", classAverage));
        System.out.println("Highest grade in class: " + classMax);
        System.out.println("Lowest grade in class: " + classMin);
    }

    static void findTopStudent(String[] names, double[][] grades) {
        double bestAverage = 0;
        int bestStudentIndex = 0;

        for (int i = 0; i < names.length; i++) {
            double average = calculateAverage(grades[i]);
            if (average > bestAverage) {
                bestAverage = average;
                bestStudentIndex = i;
            }
        }

        System.out.println("\n--- Best Student ---");
        System.out.println("Name: " + names[bestStudentIndex]);
        System.out.println("Average: " + String.format("%.2f", bestAverage));
    }

    static void findWorstStudent(String[] names, double[][] grades) {
        double worstAverage = Double.MAX_VALUE;
        int worstStudentIndex = 0;

        for (int i = 0; i < names.length; i++) {
            double average = calculateAverage(grades[i]);
            if (average < worstAverage) {
                worstAverage = average;
                worstStudentIndex = i;
            }
        }

        System.out.println("\n--- Student Needing Help ---");
        System.out.println("Name: " + names[worstStudentIndex]);
        System.out.println("Average: " + String.format("%.2f", worstAverage));
    }

    static void addGradeToStudent(String[] names, double[][] grades, Scanner scanner) {
        System.out.print("Enter student name: ");
        String searchName = scanner.next();

        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(searchName)) {
                System.out.print("Enter new grade (0-20): ");
                double newGrade = scanner.nextDouble();

                double[] newGrades = new double[grades[i].length + 1];
                for (int j = 0; j < grades[i].length; j++) {
                    newGrades[j] = grades[i][j];
                }
                newGrades[grades[i].length] = newGrade;
                grades[i] = newGrades;

                System.out.println("Grade added successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void displayClassRanking(String[] names, double[][] grades) {
        System.out.println("\n--- Class Ranking ---");

        double[] averages = new double[names.length];
        for (int i = 0; i < names.length; i++) {
            averages[i] = calculateAverage(grades[i]);
        }

        for (int rank = 1; rank <= names.length; rank++) {
            double bestAverage = -1;
            int bestIndex = -1;

            for (int i = 0; i < names.length; i++) {
                if (averages[i] > bestAverage) {
                    bestAverage = averages[i];
                    bestIndex = i;
                }
            }

            System.out.println(rank + ". " + names[bestIndex] + " - Average: " + String.format("%.2f", bestAverage));
            averages[bestIndex] = -1;
        }
    }

    static double calculateAverage(double[] grades) {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    static double findMin(double[] grades) {
        double min = grades[0];
        for (double grade : grades) {
            if (grade < min) {
                min = grade;
            }
        }
        return min;
    }

    static double findMax(double[] grades) {
        double max = grades[0];
        for (double grade : grades) {
            if (grade > max) {
                max = grade;
            }
        }
        return max;
    }
}