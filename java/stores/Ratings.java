
package stores;

import java.util.Calendar;

import interfaces.IRatings;
import structures.*;

import java.util.Collections;
import java.util.Comparator;
import java.lang.Float;
import java.util.Arrays;


public class Ratings implements IRatings {


    HashMap<Integer,RatingObject> userHashMap;
    HashMap<Integer,RatingObject> uniqueUserHashMap;
    HashMap<Integer,RatingObject> movieHashMap;
    HashMap<Integer,RatingObject> uniqueMovieHashMap;
    HashMap<Integer,RatingObject> userMovieHashMap;
    
    PArrayList<RatingObject> objectArrayList;


    
    

    /**
     * The constructor for the Ratings data store. This is where you should
     * initialise your data structures.
     */

    public Ratings() {
        int hashMapSize = 10000;
        userHashMap = new HashMap<Integer,RatingObject>(hashMapSize);
        uniqueUserHashMap = new HashMap<Integer,RatingObject>(100000);
        movieHashMap = new HashMap<Integer,RatingObject>(hashMapSize);
        uniqueMovieHashMap = new HashMap<Integer,RatingObject>(100000);
        userMovieHashMap = new HashMap<Integer,RatingObject>(hashMapSize);
        
        objectArrayList = new PArrayList<RatingObject>();
        
    }

    /**
     * Adds a rating to the data structure. The rating is made unique by its user ID
     * and its movie ID
     * 
     * @param userID    The user ID
     * @param movieID   The movie ID
     * @param rating    The rating gave to the film by this user (between 0 and 5
     *                  inclusive)
     * @param timestamp The time at which the rating was made
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean add(int userID, int movieID, float rating, Calendar timestamp) {
        //System.out.println("Here...");
          
        String stringUserID = String.format("%03d", userID);  
        String stringMovieID = String.format("%06d", movieID);
        RatingObject theRatingObject = new RatingObject(userID, movieID, rating, timestamp);
        
        userMovieHashMap.add(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)), theRatingObject);
        userHashMap.add(Integer.valueOf(userID), theRatingObject);
        uniqueUserHashMap.set(Integer.valueOf(userID), theRatingObject);
        uniqueMovieHashMap.set(Integer.valueOf(movieID), theRatingObject);
        movieHashMap.add(Integer.valueOf(movieID), theRatingObject);
        objectArrayList.add(theRatingObject);
        

        return true;
    }

    /**
     * Removes a given rating, using the user ID and the movie ID as the unique
     * identifier
     * 
     * @param userID  The user ID
     * @param movieID The movie ID
     * @return TRUE if the data was removed successfully, FALSE otherwise
     */
    @Override
    public boolean remove(int userID, int movieID) {
          
        String stringUserID = String.format("%03d", userID);
        String stringMovieID = String.format("%06d", movieID);
        //main ID is removed
       
        RatingObject ratingObjectToRemove = userMovieHashMap.get(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)));

        //objects with the relevent user id / movie id are removed from their hashmaps
        userMovieHashMap.remove(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)), ratingObjectToRemove);
        userHashMap.remove(Integer.valueOf(userID), ratingObjectToRemove);
        uniqueUserHashMap.remove(Integer.valueOf(userID), ratingObjectToRemove);
        movieHashMap.remove(Integer.valueOf(movieID), ratingObjectToRemove);
        uniqueMovieHashMap.remove(Integer.valueOf(movieID), ratingObjectToRemove);
        objectArrayList.remove(ratingObjectToRemove);
        
        
        return true;
    }

    /**
     * Sets a rating for a given user ID and movie ID. Therefore, should the given
     * user have already rated the given movie, the new data should overwrite the
     * existing rating. However, if the given user has not already rated the given
     * movie, then this rating should be added to the data structure
     * 
     * @param userID    The user ID
     * @param movieID   The movie ID
     * @param rating    The new rating to be given to the film by this user (between
     *                  0 and 5 inclusive)
     * @param timestamp The time at which the rating was made
     * @return TRUE if the data able to be added/updated, FALSE otherwise
     */
    @Override
    public boolean set(int userID, int movieID, float rating, Calendar timestamp) {
          
        String stringUserID = String.format("%03d", userID);  
        String stringMovieID = String.format("%06d", movieID);
        RatingObject theRatingObject = new RatingObject(userID, movieID, rating, timestamp);
        RatingObject oldRatingObject = userMovieHashMap.get(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)));

        // Add the rating object to the userMovieHashMap
        if (oldRatingObject == null){  //rating is not inside the userMovieHashMap
            
            userMovieHashMap.add(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)), theRatingObject);
            userHashMap.add(Integer.valueOf(userID), theRatingObject);
            uniqueUserHashMap.set(Integer.valueOf(userID), theRatingObject);
            movieHashMap.add(Integer.valueOf(movieID), theRatingObject);
            uniqueMovieHashMap.set(Integer.valueOf(movieID), theRatingObject);
            objectArrayList.add(theRatingObject);
            return true;
        }
        
    
        userMovieHashMap.set(Integer.parseInt(String.format("%s%s", stringUserID, stringMovieID)), theRatingObject);
        userHashMap.set(Integer.valueOf(userID), theRatingObject);
        uniqueUserHashMap.set(Integer.valueOf(userID), theRatingObject);
        movieHashMap.set(Integer.valueOf(movieID), theRatingObject);
        uniqueMovieHashMap.set(Integer.valueOf(movieID), theRatingObject);
        objectArrayList.remove(oldRatingObject); //can also find indexOf and Set
        objectArrayList.add(theRatingObject);

        return true;
    }

    /**
     * Find all ratings between a given start date and end date. If a rating falls
     * exactly on a given start date or a given end date, then this should not be
     * included
     * 
     * @param start The start time for the range
     * @param end   The end time for the range
     * @return An array of ratings between start and end. If there are no ratings,
     *         then return an empty array
     * 
     * We can use tree to find 
     */
    @Override
public float[] getRatingsBetween(Calendar start, Calendar end) {
      
    PArrayList<Float> result = new PArrayList<>();
    for (int i = 0; i < objectArrayList.size(); i++) {
        if (objectArrayList.get(i).getTimestamp().compareTo(start) > 0
                && objectArrayList.get(i).getTimestamp().compareTo(end) < 0) {
            result.add(objectArrayList.get(i).getRating());
        }
    }

    float[] primitiveFloatArray = new float[result.size()];
    for (int i = 0; i < result.size(); i++) {
        primitiveFloatArray[i] = result.get(i);
    }

    return primitiveFloatArray;
}

    /**
     * Find all ratings for a given film, between a given start date and end date.
     * If a rating falls exactly on a given start date or a given end date, then
     * this should not be included
     * 
     * @param movieID The movie ID
     * @param start   The start time for the range
     * @param end     The end time for the range
     * @return An array of ratings between start and end for a given film. If there
     *         are no ratings, then return an empty array
     */
    @Override
    public float[] getMovieRatingsBetween(int movieID, Calendar start, Calendar end) {
          
        PArrayList<Float> result = new PArrayList<>();
        // Returns the rating of all objects in the list.
        for (int i = 0; i < objectArrayList.size(); i++){
            // Returns the rating of the movie.
            if(objectArrayList.get(i).getTimestamp().compareTo(start) > 0
            && objectArrayList.get(i).getTimestamp().compareTo(end) < 0
            && objectArrayList.get(i).getMovieID() == movieID
            ){
                result.add(objectArrayList.get(i).getRating());
            }

        }
        float[] primitiveFloatArray = new float[result.size()];
        // Sets the primitive float array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveFloatArray[i] = result.get(i);
        }

    return primitiveFloatArray;

    }

    /**
     * Find all ratings for a given user, between a given start date and end date.
     * If a rating falls exactly on a given start date or a given end date, then
     * this should not be included
     * 
     * @param userID The user ID
     * @param start  The start time for the range
     * @param end    The end time for the range
     * @return An array of ratings between start and end for a given user. If there
     *         are no ratings, then return an empty array
     */
    @Override
    public float[] getUserRatingsBetween(int userID, Calendar start, Calendar end) {
          
    
        PArrayList<Float> result = new PArrayList<>();
        // Returns the rating of all objects in the arraylist if they are within the boundries set.
        for (int i = 0; i < objectArrayList.size(); i++){
            // Returns the rating of the user in the list.
            if(objectArrayList.get(i).getTimestamp().compareTo(start) > 0
            && objectArrayList.get(i).getTimestamp().compareTo(end) < 0
            && objectArrayList.get(i).getUserID() == userID
            ){
                result.add(objectArrayList.get(i).getRating());
            }

        }
        float[] primitiveFloatArray = new float[result.size()];
        // Sets the primitive float array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveFloatArray[i] = result.get(i);
        }
        return primitiveFloatArray;

    }

    /**
     * Get all the ratings for a given film
     * 
     * @param movieID The movie ID
     * @return An array of ratings. If there are no ratings or the film cannot be
     *         found, then return an empty array
     */
    @Override
    public float[] getMovieRatings(int movieID) {
          
        // Returns the movie s movie values.
        if (movieHashMap.getAll(movieID).size() == 0){
            return new float[0];
        }
        PArrayList<RatingObject> ALofRatingObjects = movieHashMap.getAll(movieID);
        PArrayList<Float> result = new PArrayList<>();
        // Returns the rating of all ALofRatingObjects in the result set.
        for (int i = 0; i < ALofRatingObjects.size(); i++){
            result.add(ALofRatingObjects.get(i).getRating());

        }
        float[] primitiveFloatArray = new float[result.size()];
        // Sets the primitive float array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveFloatArray[i] = result.get(i);
        }
        return primitiveFloatArray;
    }

    /**
     * Get all the ratings for a given user
     * 
     * @param userID The user ID
     * @return An array of ratings. If there are no ratings or the user cannot be
     *         found, then return an empty array
     */
    @Override
    public float[] getUserRatings(int userID) {
          
        // Returns the user s data as a float array.
        if (userHashMap.getAll(userID).size() == 0){
            return new float[0];
        }
        PArrayList<RatingObject> ALofRatingObjects = userHashMap.getAll(userID); //the user HashMap will get all of the values that have this key of UserID
        PArrayList<Float> result = new PArrayList<>();
        // This will iterate over all the objects and add the ratings of each object into an arraylist result.
        for (int i = 0; i < ALofRatingObjects.size(); i++){ //iterate through all of the objects and add the ratings of each object into an arraylist result
            result.add(ALofRatingObjects.get(i).getRating());
        }

        float[] primitiveFloatArray = new float[result.size()];
        // Sets the primitive float array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveFloatArray[i] = result.get(i);
        }
        return primitiveFloatArray;
    }



    /**
     * Get the average rating for a given film
     * 
     * @param movieID The movie ID
     * @return Produces the average rating for a given film. If the film cannot be
     *         found, or there are no rating, return 0
     */
    @Override
    public float getMovieAverageRatings(int movieID) {
        PArrayList<RatingObject> ALofRatingObjects = movieHashMap.getAll(movieID);
        float total = 0;
        // Calculates the total rating of all ALofRatingObjects
        for (int i = 0; i < ALofRatingObjects.size(); i++){
            total = (ALofRatingObjects.get(i).getRating()) + total;
        }
        // Returns the total number of alof rating objects
        if (ALofRatingObjects.size() != 0){
            return (total /ALofRatingObjects.size());
        }
        return 0;
    }

    /**
     * Get the average rating for a given user
     * 
     * @param userID The user ID
     * @return Produces the average rating for a given user. If the user cannot be
     *         found, or there are no rating, return 0
     */
    @Override
    public float getUserAverageRatings(int userID) {
          
        PArrayList<RatingObject> ALofRatingObjects = userHashMap.getAll(userID); //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
        float total = (float) 0.0;
        // Calculates the total rating of all ALofRatingObjects
        for (int i = 0; i < ALofRatingObjects.size(); i++){
            total = (ALofRatingObjects.get(i).getRating()) + total;
        }
        // Returns the total number in AL of rating objects
        if (ALofRatingObjects.size() != 0){
            return (total /ALofRatingObjects.size());
        }
        return 0;
    }

    /**
     * Gets the top N films with the most ratings, in order from most to least
     * 
     * @param num The number of films that should be returned
     * @return A sorted array of film IDs with the most ratings. The array should be
     *         no larger than num. If there are less than num films in the store,
     *         then the array should be the same length as the number of films
     */
    @Override
    public int[] getTopMovies(int num) {
        PArrayList<Integer> result = new PArrayList<Integer>();
        PArrayList<RatingObject> uniqueMovieObjects = uniqueMovieHashMap.getAllValues();
        System.out.println("uniqueMovieObjects");
        System.out.println(uniqueMovieObjects);
        PArrayList<Integer> uniqueMovies = new PArrayList<Integer>();

        // Add all unique movie objects to the list of unique movie objects.
        for (int i = 0; i < uniqueMovieObjects.size(); i++){
            uniqueMovies.add(uniqueMovieObjects.get(i).getMovieID());
        }

        // Returns the largest movie ID in movieHashMap.
        for (int k = 0; k < num; k++){
            
            int maxNumberOfRatings = -1;
            int maxMovieIDRatings = -1;
            // Finds the largest number of movie IDs in the movie map.
            for (int i = 0; i < uniqueMovies.size(); i++ ){
                Integer currentMovieID = uniqueMovies.get(i);
                int numberOfRatings = movieHashMap.getAll(currentMovieID).size();
                // Sets the maximum number of ratings to be used for the movie.
                if (numberOfRatings > maxNumberOfRatings) {
                    maxNumberOfRatings = numberOfRatings;
                    maxMovieIDRatings = currentMovieID;
                 }
            }
            result.add(maxMovieIDRatings);
            uniqueMovies.remove(maxMovieIDRatings);
            
        }
        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        System.out.println(Arrays.toString(primitiveIntArray));
        return primitiveIntArray;
    }
    
    
    
    
    

    /**
     * Gets the top N users with the most ratings, in order from most to least
     * 
     * @param num The number of users that should be returned
     * @return A sorted array of user IDs with the most ratings. The array should be
     *         no larger than num. If there are less than num users in the store,
     *         then the array should be the same length as the number of users
     */
    @Override
    public int[] getMostRatedUsers(int num) {
        PArrayList<Integer> result = new PArrayList<Integer>();
        PArrayList<RatingObject> uniqueUserObjects = uniqueUserHashMap.getAllValues();
        PArrayList<Integer> uniqueUsers = new PArrayList<Integer>();
        
        // Add all unique users to the list of unique users.
        for (int i = 0; i < uniqueUserObjects.size(); i++){
            uniqueUsers.add(uniqueUserObjects.get(i).getUserID());
        }

        // Returns the maximal ratings of all unique users.
        for (int k = 0; k < num; k++){
            // for each unique user we can add that user.getAll size to the result
            //if the result reaches the size of num then we return it
            int maxNumberOfRatings = -1;
            int maxUserIDRatings = -1;
            // Find the max number of users that are unique.
            for (int i = 0; i < uniqueUsers.size(); i++ ){
                Integer currentUserID = uniqueUsers.get(i);
                int numberOfRatings = userHashMap.getAll(currentUserID).size();
                // Sets the maximum number of ratings to be returned.
                if (numberOfRatings > maxNumberOfRatings) {
                    maxNumberOfRatings = numberOfRatings;
                    maxUserIDRatings = currentUserID;
                 }
            }
            result.add(maxUserIDRatings);
            uniqueUsers.remove(maxUserIDRatings);
            
        }


        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        System.out.println(Arrays.toString(primitiveIntArray));
        return primitiveIntArray;
    }
    

// can use the userID and get All function to see how many ratings there are for each user
    

    /**
     * Gets the number of ratings in the data structure
     * 
     * @return The number of ratings in the data structure
     */
    @Override
    public int size() {
        return objectArrayList.size();
    }

}
