public class Contact
 {
    private String personName;
    private String personId;
    private int age;
    private String mobileNumber;
    private char gender;

    // Empty constructor
    public Contact() 
	{
    }

    // Parameterized constructor
    public Contact(String personName, String personId, int age, String mobileNumber, char gender) 
	{
        this.personName = personName;
        this.personId = personId;
        this.age = age;
        this.mobileNumber = mobileNumber;
        this.gender = gender;
    }

    // Getter and Setter methods for private properties
    public String getPersonName() 
	{
        return personName;
    }

    public void setPersonName(String personName)
	{
        this.personName = personName;
    }

    public String getPersonId() 
	{
        return personId;
    }

    public void setPersonId(String personId) 
	{
        this.personId = personId;
    }

    public int getAge()
	{
        return age;
    }

    public void setAge(int age) 
	{
        this.age = age;
    }

    public String getMobileNumber()
	{
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) 
	{
        this.mobileNumber = mobileNumber;
    }

    public char getGender() 
	{
        return gender;
    }

    public void setGender(char gender)
	{
        this.gender = gender;
    }

    // Method to show contact information
    public void ShowPersonInfo() 
	{
        System.out.println("Person Name: " + personName);
        System.out.println("Person ID: " + personId);
        System.out.println("Age: " + age);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Gender: " + gender);
    }

    // Method to detect mobile operator
    public void DetectMobileOperator()
	{
        // Assuming you have a way to determine the operator from the mobile number
        // For this example, let's simply check the first few digits of the mobile number
        if (mobileNumber.startsWith("017") || mobileNumber.startsWith("018"))
		{
            System.out.println("Mobile Operator: Grameenphone (GP)");
        } 
		else if (mobileNumber.startsWith("019") || mobileNumber.startsWith("015"))
		{
            System.out.println("Mobile Operator: Banglalink (Robi)");
        } 
		else 
		{
            System.out.println("Mobile Operator: Unknown");
        }
    }

    
}
