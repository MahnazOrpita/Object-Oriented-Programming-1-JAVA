 public class Start
 {
      public static void main(String[] args)
	  {
		  
        // Create four Book objects and store them in an array.
        Book[] books = new Book[4];
		
        books[0] = new Book("Book 1", "Author 1", "ID001", "Fiction", 5);
        books[1] = new Book("Book 2", "Author 2", "ID002", "Non-Fiction", 3);
        books[2] = new Book("Book 3", "Author 3", "ID003", "Science", 2);
        books[3] = new Book("Book 4", "Author 4", "ID004", "Mystery", 7);

        // Display information about all the books.
        for(Book book : books) 
		{
            book.ShowBookInfo();
        }

        // Add more copies to the first book and display the updated information.
        books[0].AddBookCopy(3);
        books[0].ShowBookInfo();


        // Display the total number of unique books
        Book.totalNumberOfUniqueBooks();
       }

 }