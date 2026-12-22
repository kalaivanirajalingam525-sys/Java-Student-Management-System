import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

static Scanner sc = new Scanner(System.in);

static void addStudent() {
    try (Connection con = DBConnection.getConnection()) {
        String sql = "INSERT INTO students(name, age, department, email, marks) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Name: ");
        ps.setString(1, sc.nextLine());

        System.out.print("Enter Age: ");
        ps.setInt(2, Integer.parseInt(sc.nextLine()));

        System.out.print("Enter Department: ");
        ps.setString(3, sc.nextLine());

        System.out.print("Enter Email: ");
        ps.setString(4, sc.nextLine());

        System.out.print("Enter Marks: ");
        ps.setDouble(5, Double.parseDouble(sc.nextLine()));

        ps.executeUpdate();
        System.out.println("Student added successfully!");

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

static void viewStudents() {
    try (Connection con = DBConnection.getConnection()) {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println("\nID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Marks: " + rs.getDouble("marks"));
            System.out.println("--------------------");
        }

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

static void searchStudent() {
    try (Connection con = DBConnection.getConnection()) {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "SELECT * FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Marks: " + rs.getDouble("marks"));
        } else {
            System.out.println("Student not found!");
        }

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

static void updateStudent() {
    try (Connection con = DBConnection.getConnection()) {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE students SET name=?, age=?, department=?, email=?, marks=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, department);
        ps.setString(4, email);
        ps.setDouble(5, marks);
        ps.setInt(6, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student updated successfully!");
        else
            System.out.println("Student not found!");

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

static void deleteStudent() {
    try (Connection con = DBConnection.getConnection()) {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student deleted successfully!");
        else
            System.out.println("Student not found!");

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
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
        System.out.println("6. Exit");

        System.out.print("Enter your choice: ");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1: addStudent(); break;
            case 2: viewStudents(); break;
            case 3: searchStudent(); break;
            case 4: updateStudent(); break;
            case 5: deleteStudent(); break;
            case 6:
                System.out.println("Thank you!");
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }
}

}