public class Start
{
     public static void main(String[] args) 

    {
        // Create an array to store 4 Contact objects
        Contact[] contacts = new Contact[4];

        // Create Contact objects and store them in the array
        contacts[0] = new Contact("Salam", "12345", 30, "01712345678", 'M');
        contacts[1] = new Contact("Mina", "67890", 25, "01887654321", 'F');
        contacts[2] = new Contact("Rina", "54321", 22, "01976543210", 'F');
        contacts[3] = new Contact("Kalam", "98765", 35, "01565432109", 'M');

        // Display the details of all contacts
        for (Contact contact : contacts)
			{
            contact.ShowPersonInfo();
            contact.DetectMobileOperator();
            System.out.println();
           }
    }
}