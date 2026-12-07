
package jdbcpractise.app;

import java.util.List;
import java.util.Scanner;

import jdbcpractise.dao.StudentDAO;
import jdbcpractise.model.Student;

public class Main {

	static Scanner sc = new Scanner(System.in);

	static StudentDAO dao = new StudentDAO();

	public static void main(String[] args) {

		int choice;

		do {

			System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Search Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			choice = readInt();

			switch (choice) {

			case 1:
				addStudents();
				break;

			case 2:
				viewStudents();
				break;

			case 3:
				searchStudent();
				break;

			case 4:
				updateStudent();
				break;

			case 5:
				deleteStudent();
				break;

			case 6:
				System.out.println("Thank you for using Student Management System!");
				break;

			default:
				System.out.println("Invalid choice! Please try again.");
			}

		} while (choice != 6);

		sc.close();
	}

	// 1. ADD STUDENT
	public static void addStudents() {

		System.out.println("\n--- ADD STUDENT ---");

		System.out.print("Enter ID: ");
		int id = readPositiveInt();

		System.out.print("Enter Name: ");
		String name = readText();

		System.out.print("Enter Age: ");
		int age = readPositiveInt();

		System.out.print("Enter Department: ");
		String department = readText();

		Student s = new Student(id, name, age, department);

		boolean result = dao.addStudent(s);

		if (result) {
			System.out.println("Student added successfully!");
		} else {
			System.out.println("Unable to add student.");
		}
	}

	// 2. VIEW ALL STUDENTS
	public static void viewStudents() {

		System.out.println("\n--- ALL STUDENTS ---");

		List<Student> students = dao.getAllStudents();

		if (students.isEmpty()) {
			System.out.println("No students found.");
		} else {
			
			System.out.printf(
				    "%-10s %-20s %-10s %-15s%n",
				    "ID", "NAME", "AGE", "DEPARTMENT"
				);

				System.out.println("-----------------------------------------------");

				for (Student s : students) {

				    System.out.printf(
				        "%-10d %-20s %-10d %-15s%n",
				        s.getId(),
				        s.getName(),
				        s.getAge(),
				        s.getDepartment()
				    );
				}

			
		}
	}

	// 3. SEARCH STUDENT
	public static void searchStudent() {

		System.out.println("\n--- SEARCH STUDENT ---");

		System.out.print("Enter Student ID: ");
		int id = readPositiveInt();

		Student s = dao.getStudentById(id);

		if (s != null) {

			System.out.println("Student Found!");
			System.out.println("ID: " + s.getId());
			System.out.println("Name: " + s.getName());
			System.out.println("Age: " + s.getAge());
			System.out.println("Department: " + s.getDepartment());

		} else {
			System.out.println("Student not found.");
		}
	}

	// 4. UPDATE STUDENT

	public static void updateStudent() {

		System.out.println("\n--- UPDATE STUDENT ---");

		System.out.print("Enter Student ID: ");
		int id = readPositiveInt();

		// First check whether the student exists
		Student existing = dao.getStudentById(id);

		if (existing == null) {
			System.out.println("Student not found!");
			return;
		}

		System.out.println("Current student details:");
		System.out.println("Name: " + existing.getName());
		System.out.println("Age: " + existing.getAge());
		System.out.println("Department: " + existing.getDepartment());

		System.out.println("\nEnter new details:");

		System.out.print("Enter New Name: ");
		String name = readText();

		System.out.print("Enter New Age: ");
		int age = readPositiveInt();

		System.out.print("Enter New Department: ");
		String department = readText();

		Student s = new Student(id, name, age, department);

		boolean result = dao.updateStudent(s);

		if (result) {
			System.out.println("Student updated successfully!");
		} else {
			System.out.println("Unable to update student.");
		}
	}

	// 5. DELETE STUDENT

	public static void deleteStudent() {

		System.out.println("\n--- DELETE STUDENT ---");

		System.out.print("Enter Student ID: ");
		int id = readPositiveInt();

		Student existing = dao.getStudentById(id);

		if (existing == null) {
			System.out.println("Student not found!");
			return;
		}

		System.out.println("\nStudent details:");
		System.out.println("ID: " + existing.getId());
		System.out.println("Name: " + existing.getName());
		System.out.println("Age: " + existing.getAge());
		System.out.println("Department: " + existing.getDepartment());

		System.out.print("\nAre you sure you want to delete? (Y/N): ");

		String confirm = sc.nextLine().trim();

		if (confirm.equalsIgnoreCase("Y")) {

			boolean result = dao.deleteStudent(id);

			if (result) {
				System.out.println("Student deleted successfully!");
			} else {
				System.out.println("Unable to delete student.");
			}

		} else {
			System.out.println("Deletion cancelled.");
		}
	}

	// HELPER METHOD: READ INTEGER
	public static int readInt() {

		while (true) {

			try {
				int value = Integer.parseInt(sc.nextLine().trim());
				return value;

			} catch (NumberFormatException e) {
				System.out.print("Please enter a valid number: ");
			}
		}
	}

	// HELPER METHOD: READ POSITIVE INTEGER
	public static int readPositiveInt() {

		while (true) {

			int value = readInt();

			if (value > 0) {
				return value;
			}

			System.out.print("Enter a number greater than zero: ");
		}
	}

	// HELPER METHOD: READ NON-EMPTY TEXT
	public static String readText() {

		while (true) {

			String value = sc.nextLine().trim();

			if (!value.isEmpty()) {
				return value;
			}

			System.out.print("This field cannot be empty. Enter again: ");
		}
	}
}
