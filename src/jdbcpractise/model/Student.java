package jdbcpractise.model;

public class Student {

	
		// TODO Auto-generated constructor stub
		private int id;
		private String name;
	    private int age;
	    private String department;
	    
	    
	    
	    public Student(int id, String name, int age, String department) 
	    {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.department = department;
	    }
	    
	    
	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public int getAge() {
	        return age;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    // Setters
	    public void setId(int id) {
	        this.id = id;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setAge(int age) {
	        this.age = age;
	    }

	    public void setDepartment(String department) {
	        this.department = department;
	    }
	}





