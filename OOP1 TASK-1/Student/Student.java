public class Student
{
	private String name; 
	private String id; 
	private String department; 
	private float cgpa; 
	
	//Empty_CONSTRUCTOR
	public Student()
	{		
		//System.out.println("Empty StudentInfo");
		
		this.name= "No name set yet";
		this.id="XX-XXXXX-X";
		this.department="Not set yet";
		this.cgpa=0.0f;
	}
	
	//PARAMETERIZED_CONSTRUCTOR
	public Student(String name,String id,String department,float cgpa)
	{
		//System.out.println("Parameterized Student-P");
		
		this.name = name;
		this.id = id;
		this.department = department;
		this.cgpa=cgpa;
	}

    //SETTER_METHOD
	public void setName(String name)
	{
		this.name = name;
	}
	public void setId(String id)
	{
		this.id = id;
	}
	public void setDepartment(String department)
	{
		this.department= department;
	}
	public void setCgpa(float cgpa)
	{
	  {
		if(cgpa>=0.0 && cgpa<=4.0)
		{
			this.cgpa=cgpa;
		}
		else
		{
		  System.out.println("Invalid Cgpa");
	    }
	 }
		this.cgpa= cgpa;
	}
	
	//GETTER_METHOD
	public String getName()
	{
		return name;
	}
	public String getId()
	{
		return id;
	}
	public String getDepartment()
	{
		return department;
	}
	public float getCgpa()
	{
		return cgpa;
	}
	
	//SHOWINFO_METHOD
	public void showInfo()
	{
		System.out.println("Student Name: "+name);
		System.out.println("Student Id: "+id);
		System.out.println("Student Department: "+department);
		System.out.println("Student Cgpa: "+cgpa);
		
	}
	
}