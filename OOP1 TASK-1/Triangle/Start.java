public class Start
{
	public static void main(String []args)
	{
		Triangle t1=new Triangle(3,4,5);
		Triangle t2=new Triangle(2,2,2);
		Triangle t3=new Triangle(3,4,3);
		
		t1.showInfo();
		t2.showInfo();
		t3.showInfo();
		
		t1.testTriangle();
		t2.testTriangle();
		t3.testTriangle();


		
	}
}