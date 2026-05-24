/*
 * Activity 2.2.9
 *
 * A Book class for the MediaLibrary program
 */
public class Book
{
  private String title;
  private String author;
  private int rating;
  public String info = "\"" + title + "\", written by " + author;

  /*** Constructor ****/
  public Book(String t, String a)
  {
    title = t;
    author = a;
    rating = 0;
    //System.out.println("Adding book " + t);
  }
  /***
  public String getInfo()
  {
    return "The current book information is " + info;
  }***/

   /*** Accessor methods ***/
  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }
  
  public int getRating() {
    return rating;
  }
  
  public String toString() 
  {
    String info = "\"" + title + "\", written by " + author;
    if (rating != 0) 
    { 
      info += ", rating is " + rating;
    }
    return info;
  }

  /*** Mutator methods ***/
  public void setTitle(String t) {
    int title = this.t;
  
  }

  public void setAuthor(String a) {
    int author = this.a;
  }

  public void adjustRating(int r){
    int rating = this.rating;
    if(rating + r >= 0 && rating + r <= 10){
      rating += r;
    }
      
  }

  public boolean equals(Book b) {
    return this.title.equals(b.title) && this.author.equals(b.author);
  }
}
