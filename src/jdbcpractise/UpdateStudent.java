package jdbcpractise;

import java.sql.*;

public class UpdateStudent {
	
	public static void main(String[] args)
	{
		
		String url="jdbc:mysql://localhost:3306/student_db";
		String username="root";
		String password="password@2110";
		String query="SELECT * FROM student";
		
		
		try {
			Connection con=DriverManager.getConnection(url,username,password);
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery(query);
			
			 
			
			
			while(rs.next())
			{
				int id=rs.getInt("id");
				String name=rs.getString("name");
				int age=rs.getInt("age");
				String dept=rs.getString("department");
				
				System.out.println(id + " " + name + " " + age + " " + dept);
			}
			
			rs.close();
			st.close();
			con.close();
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
