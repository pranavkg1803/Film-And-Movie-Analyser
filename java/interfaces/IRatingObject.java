package interfaces;
import java.lang.Comparable;
import java.util.Calendar;

public interface IRatingObject{ // extends Comparable<ICrew> 

    public int getUserID();

    public int getMovieID();

    public float getRating();

    public Calendar getTimestamp();

    public void setUserID(int userID);

    public void setMovieID(int MovieID);

    public void setRating(float rating);

    public void setTimestamp(Calendar timestamp);

    //public int compareTo(ICrew o);

    public String toString();
}
