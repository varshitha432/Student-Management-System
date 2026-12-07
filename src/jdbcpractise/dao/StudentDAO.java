
package jdbcpractise.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jdbcpractise.model.Student;
import jdbcpractise.util.DBConnection;

public class StudentDAO {

	// 1. ADD STUDENT
	public boolean addStudent(Student s) {

		String query = "INSERT INTO student VALUES (?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, s.getId());
			ps.setString(2, s.getName());
			ps.setInt(3, s.getAge());
			ps.setString(4, s.getDepartment());

			return ps.executeUpdate() > 0;

		}catch (SQLException e) {

		    if ("23000".equals(e.getSQLState())) {
		        System.out.println("Student ID already exists!");
		    } else {
		        System.out.println("Database error: " + e.getMessage());
		    }
		}
		return false;
	}

	// 2. VIEW ALL STUDENTS
	public List<Student> getAllStudents() {

		List<Student> students = new ArrayList<>();

		String query = "SELECT * FROM student";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Student s = new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"),
						rs.getString("department"));

				students.add(s);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return students;
	}

	// 3. SEARCH STUDENT BY ID
	public Student getStudentById(int id) {

		String query = "SELECT * FROM student WHERE id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					return new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"),
							rs.getString("department"));
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// 4. UPDATE STUDENT
	public boolean updateStudent(Student s) {

		String query = "UPDATE student SET name = ?, age = ?, department = ? WHERE id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, s.getName());
			ps.setInt(2, s.getAge());
			ps.setString(3, s.getDepartment());
			ps.setInt(4, s.getId());

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// 5. DELETE STUDENT
	public boolean deleteStudent(int id) {

		String query = "DELETE FROM student WHERE id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, id);

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}
}
