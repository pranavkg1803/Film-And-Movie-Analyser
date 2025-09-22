package stores;
import java.util.Calendar;

import interfaces.IRatingObject;

public class RatingObject implements interfaces.IRatingObject {

    private int userID = -1;
    private int movieID = -1;
    private float rating = 0;
    private Calendar timestamp = null;
    

    public RatingObject(int userID, int movieID, float rating, Calendar timestamp) {
        this.userID = userID;
        this.movieID = movieID;
        this.rating = rating;
        this.timestamp = timestamp;
    }

    

    @Override
    public int getUserID() {
        return userID;
    }

    @Override
    public int getMovieID() {
        return movieID;
    }

    @Override
    public float getRating() {
        return rating;
    }

    @Override
    public Calendar getTimestamp() {
        return timestamp;
    }


    @Override
    public void setUserID(int userID) {
        this.userID = userID;        
    }

    @Override
    public void setMovieID(int movieID) {
        this.movieID = movieID;        
    }

    @Override
    public void setRating(float rating) {
        this.rating = rating;        
    }

    @Override
    public void setTimestamp(Calendar timestamp) {
        this.timestamp = timestamp;        
    }
    
    //@Override
    //public int compareTo(IRatingObject o) {
      //  return ((Integer) id).compareTo(o.getID());
    //}

    @Override
    public String toString() {
        return "userID: " + userID + "\tmovieID: " + movieID + "\trating : " + rating + "\ttimestamp: " + timestamp;
    }




}



