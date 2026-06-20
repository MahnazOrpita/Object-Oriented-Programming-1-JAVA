public class Book 
{
    private String bookName;
    private String bookAuthor;
    private String bookId;
    private String bookType;
    private int bookCopy;

    // Static variable to keep track of the total number of unique books.
    private static int bookCounter ;


    // Empty constructor
    public Book() 
	{
        this("", "", "", "", 0);
    }
	

    // Parameterized constructor
    public Book(String bookName, String bookAuthor, String bookId, String bookType, int bookCopy)
	{
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.bookId = bookId;
        this.bookType = bookType;
        this.bookCopy = bookCopy;

        // Increment the bookCounter when a new book is created.
        bookCounter++;
    }
	

    // Getter and Setter methods for bookCopy
    public int getBookCopy()
	{
        return bookCopy;
    }

    public void setBookCopy(int bookCopy)
	{
        this.bookCopy = bookCopy;
    }
	

    // Method to display book information
    public void ShowBookInfo()
	{
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Type: " + bookType);
        System.out.println("Number of Copies: " + bookCopy);
        System.out.println();//For space
    }

    // Method to add more copies of the book
    public void AddBookCopy(int x) 
	{
		
		bookCopy=bookCopy+x;
        /*if (x > 0) 
		{
            bookCopy += x;
            System.out.println(x + " copies added. Total copies now: " + bookCopy);
        } 
		else 
		{
            System.out.println("Invalid quantity. Please enter a positive number.");
        }*/
    }

    // Static method to display the total number of unique books
    public static void totalNumberOfUniqueBooks() 
	{
        System.out.println("Total Number of Unique Books: " + bookCounter);
    }

}