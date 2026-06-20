public class Triangle
{
	
	private int x;
	private int y;
	private int z;
	
	//CONSTRUCTOR
	public Triangle()
	{		
		System.out.println("Empty Triangle Value");
		
		this.x=0;
		this.y=0;
		this.z=0;	
	}
	
	//PARAMETERIZED_CONSTRUCTOR
	public Triangle(int x,int y,int z)
	{
		//System.out.println("Parameterized Triangle Value-P");
		this.x=x;
		this.y=y;
		this.z=z;
	}
	
    //SETTER_METHOD
	public void setX(int x)
	{
		this.x=x;
	}
	public void setY(int y)
	{
		this.y=y;
	}
	public void setZ(int z)
	{
		this.z=z;
	}
	
	public int getX()
	{
		return x;
	}
	public int getY()
	{
		return y;
	}
	public int getZ()
	{
		return z;
	}
	
	//showInfo
	public void showInfo()
	{
		System.out.println("Triangle value of x: "+x);
	    System.out.println("Triangle value of y: "+y);
		System.out.println("Triangle value of z: "+z);
	}
	
	//testTriangle
	public void testTriangle()
	{
        if (x == y && y == z)
	    {
            System.out.println("This is an equilateral triangle.");
        } 
		else if (x == y || y == z || x == z) 
		{
            System.out.println("This is an isosceles triangle.");
        } 
		else 
		{
            System.out.println("This is a scalene triangle.");
        }
    }
	
		
}
