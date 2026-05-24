public class Movie{
    String title;
    double duration;
    int rating = 0;
    public Movie(String t, double d)
    {
      title = t;
      duration = d;
      rating = 0;
    }

      /*** Accessor methods ***/
  public String getTitle() {
    return title;
  }

  public double getDuration() {
    return duration;
  }

  
  public int getRating() {
    return rating;
  }
  
  public String toString() 
  {
    String info = "\"" + title + "\", duration is " + duration + " minutes";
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



  public void adjustRating(int r){
    if(rating + r >= 0 && rating + r <= 10)
    rating += r;
  }

  public boolean equals(Movie m) {
    return this.title.equals(m.title) && this.duration == m.duration && this.rating == m.rating;
  }
}