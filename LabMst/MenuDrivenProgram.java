
package com.practice;

import java.util.*;

// ===== Custom Exception for Student List =====
class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

// ===== StudentList Class =====
class StudentList {
    private ArrayList<String> students = new ArrayList<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public void displayStudents() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("Student list is empty!");
        }
        Collections.sort(students);
        System.out.println("Sorted names: " + students);
    }
}

// ===== Average Calculator Class =====
class AverageCalculator {
    public void calculateAverage() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter numbers (type 'done' to finish):");

        while (true) {
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("done")) {
                break;
            }

            try {
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        try {
            if (numbers.isEmpty()) {
                throw new ArithmeticException("List is empty, cannot calculate average.");
            }

            int sum = 0;
            for (int n : numbers) {
                sum += n;
            }

            double average = (double) sum / numbers.size();
            System.out.println("Average: " + average);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// ===== Main Class with Menu =====
public class MenuDrivenProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList studentList = new StudentList();
        AverageCalculator avgCalc = new AverageCalculator();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Student List Operations (Question 1)");
            System.out.println("2. Calculate Average of Integers (Question 3)");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Student List Operations ---");
                    System.out.println("a. Add Student");
                    System.out.println("b. Remove Student");
                    System.out.println("c. Display Students");
                    System.out.print("Enter option: ");
                    String opt = sc.nextLine();

                    switch (opt.toLowerCase()) {
                        case "a":
                            System.out.print("Enter student name: ");
                            String name = sc.nextLine();
                            studentList.addStudent(name);
                            break;

                        case "b":
                            System.out.print("Enter student name to remove: ");
                            String remName = sc.nextLine();
                            studentList.removeStudent(remName);
                            break;

                        case "c":
                            try {
                                studentList.displayStudents();
                            } catch (EmptyListException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                        default:
                            System.out.println("Invalid option!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Average Calculator ---");
                    avgCalc.calculateAverage();
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

