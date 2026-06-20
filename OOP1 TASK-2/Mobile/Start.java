public class Start
{
 public static void main(String[] args) 
 {
        Mobile[] mobiles = new Mobile[4];

        // Creating and initializing four Mobile objects
        mobiles[0] = new Mobile("Rita", "123456789", 100.0, "Android");
        mobiles[1] = new Mobile("Nitu", "987654321", 50.0, "iOS");
        mobiles[2] = new Mobile("Rahman", "555555555", 75.0, "Android");
        mobiles[3] = new Mobile("Wahid", "999999999", 30.0, "iOS");

        // Showing the details of all Mobiles
        for (Mobile mobile : mobiles)
		{
            mobile.ShowInfo();
            System.out.println();
        }
    }
}