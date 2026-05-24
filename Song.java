/*
 * Activity 2.2.8
 *
 * A Song class for the MediaLibrary program
 */
public class Song
{
  private String title;
  private String artist;
  private int rating;

  /*** Constructor ***/
  public Song(String t)
  {
    title = t;
    //artist = a;
    rating = 0;
  }

  /*** Accessor methods ***/
  public String getTitle() {
    return title;
  }

  public String getArtist() {
    return artist;
  }

  public int getRating() {
    return rating;
  }

  public String toString()
  {
    String info = "\"" + title + "\", performed by " + artist;
    if (rating != 0)
    {
      info += ", rating is " + rating;
    }
    return info;
  }

  /*** Mutator methods ***/
  public void setTitle(String t) {
    title = t;
  }

  public void setArtist(String a) {
    artist = a;
  }

  public void adjustRating(int r) {
    if (rating + r >= 0 && rating + r <= 10)
    {
      rating += r;
    }
  }

  public boolean equals(Song s) {
    return this.title.equals(s.title) && this.artist.equals(s.artist);
  }
}
