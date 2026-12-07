package jdbcpractise;

import java.sql.*;

public class InsertStudent {
	
	public static void main(String[] args)
	{
		
		String url="jdbc:mysql://localhost:3306/student_db";
		String username="root";
		String password="password@2110";
		
		try {
			Connection con=DriverManager.getConnection(url,username,password);
			Statement st=con.createStatement();
			
			String query="UPDATE student SET age=21 WHERE department='cse'";
			
			int rows=st.executeUpdate(query);
			
			System.out.println(rows + "row updated");
			
			st.close();
			con.close();
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
