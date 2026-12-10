import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

class Student {
    int id;
    String name;
    String department;
    double marks;

    Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("--------------------");
    }
}

public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, String> studentNames = new HashMap<>();
    static HashSet<Integer> studentIds = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (students.stream().anyMatch(s -> s.id == id)) {
                System.out.println("Student ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            students.add(new Student(id, name, department, marks));

            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values!");
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine());

            for (Student s : students) {
                if (s.id == id) {
                    s.display();
                    return;
                }
            }

            System.out.println("Student not found!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");

        try {
            int id = Integer.parseInt(sc.nextLine());

            for (Student s : students) {
                if (s.id == id) {
                    System.out.print("Enter New Name: ");
                    s.name = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    s.department = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    s.marks = Double.parseDouble(sc.nextLine());

                    System.out.println("Student updated successfully!");
                    return;
                }
            }

            System.out.println("Student not found!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");

        try {
            int id = Integer.parseInt(sc.nextLine());

            boolean removed = students.removeIf(s -> s.id == id);

            if (removed) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }
    static void collectionExample() {

    studentNames.clear();
    studentIds.clear();

    for (Student s : students) {
        studentNames.put(s.id, s.name);
        studentIds.add(s.id);
    }

    System.out.println("Student Names using HashMap:");
    System.out.println(studentNames);

    System.out.println("Student IDs using HashSet:");
    System.out.println(studentIds);
}
static void saveStudents() {

    try {
        FileWriter writer = new FileWriter("students.txt");

        for (Student s : students) {
            writer.write(
                s.id + "," + s.name + "," +
                s.department + "," + s.marks + "\n"
            );
        }

        writer.close();

        System.out.println("Student records saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving records!");
    }
}
static void readStudents() {

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader("students.txt"));

        String line;

        System.out.println("Saved Student Records:");

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        reader.close();

    } catch (IOException e) {
        System.out.println("No saved records found!");
    }
}

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. View collections");
            System.out.println("7. Save Students");
            System.out.println("8. Read Students");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6: collectionExample(); break;
                    case 7: saveStudents(); break;
                    case 8: readStudents(); break;
                    case 9:
                        System.out.println("Thank you!");
                        sc.close();
                        return; 

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid choice!");
            }
        }
    }
}
