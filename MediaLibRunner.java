/*
 * Activity 2.2.9
 * 
 * The runner for the MediaLib program
 */
public class MediaLibRunner
{
  public static void main(String[] args)
  {

    MediaLib myLib = new MediaLib();
    myLib.addMovie(new Movie("Raiders of the Lost Ark", 1.9));
    myLib.addBook(new Book("1984", "Orwell"));
    myLib.addSong(new Song("In Your Eyes"));
    System.out.println(MediaLib.getOwner() + "'s Library:\n" + myLib);
    /*System.out.println(MediaLib.getOwner() + "'s Library");

    MediaLib.changeOwner("Paul");
    System.out.println("New owner: " + MediaLib.getOwner());
    
    MediaLib mediaLib = new MediaLib();
    mediaLib.addMovie(new Movie("The Matrix", 2.5));
    mediaLib.addSong(new Song("Imagine", "John Lennon"));
    System.out.println("Number of entries: " + mediaLib.getNumEntries());
    System.out.println("Library contents:\n" + mediaLib);
    System.out.println("Welcome to your Media Library");
    MediaLib myLib = new MediaLib();
    Book myBook = new Book("The Lord of the Rings", "Tolkien");

    System.out.println("Book created " + myBook);
    myLib.addBook(myBook);

    System.out.println("Library:\n" + myLib);

    int myRating = 5;
    myBook.adjustRating(myRating);
    System.out.println(myBook);

    myBook.setTitle("Lebron James: King of the Court");
    System.out.println(myBook);

    Book currBook = myLib.getBook();
    //currBook.setTitle("My Favorite Book");
    System.out.println("Current book: " + currBook);

    System.out.println(myLib);

    MediaLib newLib  =  new MediaLib();
    Book newBook = new Book("1984", "George Orwell");
    newLib.addBook(newBook);

    // System.out.println("before test:" + newBook);
    // myLib.testBook(newBook);
    // System.out.println("after test:" + newBook);

    MediaLib newLib2  =  new MediaLib();
    Book newBook2 = new Book("Animal Farm", "George Orwell");
    newLib2.addBook(newBook2);
    System.out.println(newBook2.equals(myBook));

    System.out.println(newBook2.getTitle());

    MediaLib newLib3  =  new MediaLib();
    Movie newMovie = new Movie("Inception", 1.75);
    newLib3.addMovie(newMovie);

    System.out.println("Library 3:\n" + newLib3);*/

  }
}