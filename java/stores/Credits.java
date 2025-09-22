

package stores;

import structures.*;

import interfaces.ICredits;


import structures.*;

import java.util.Collections;
import java.util.Comparator;
import java.util.Arrays;

public class Credits implements ICredits {

    HashMap<Integer,CreditsObject> movieIDHashMap;
    HashMap<Integer,CrewWrapper> crewHashMap;
    HashMap<Integer,CastWrapper> castHashMap;

    


    PArrayList<CastWrapper> castWrapperArrayList;
    PArrayList<CrewWrapper> crewWrapperArrayList;

    HashMap<Integer,Integer> uniqueCrewIDHashMap;
    HashMap<Integer,Integer> uniqueCastIDHashMap;
    PArrayList<CreditsObject> creditsObjectArrayList;
    PArrayList<Integer> movieIDArrayList;

    // maybe store objects of the Cast object and Crew object instead of 
    // the object that holds an array of each. This can be for when we are 
    // searching by crew or cast. Then when we are searching by movieID
    // we can store the CreditsObject that will have all te crew and cast.

    /**
     * The constructor for the Credits data store. This is where you should
     * initialise your data structures.
     */
    public Credits() {
        int hashMapSize        = 10000;
        movieIDHashMap         = new HashMap<Integer,CreditsObject>(hashMapSize);
        crewHashMap            = new HashMap<Integer,CrewWrapper>(hashMapSize); //Integer is the crew id not the movie id
        castHashMap            = new HashMap<Integer,CastWrapper>(hashMapSize);
        //uniqueCastHashMap    = new HashMap<Integer,CastWrapper>(hashMapSize);

        uniqueCrewIDHashMap    = new HashMap<Integer,Integer>(hashMapSize); //Integer is the crew id not the movie id
        uniqueCastIDHashMap    = new HashMap<Integer,Integer>(hashMapSize);
        
        creditsObjectArrayList = new PArrayList<CreditsObject>();
        movieIDArrayList       = new PArrayList<Integer>();
        castWrapperArrayList   = new PArrayList<CastWrapper>();
        crewWrapperArrayList   = new PArrayList<CrewWrapper>();
    }

    /**
     * Adds data about the people who worked on a given film
     * 
     * @param cast An array of all cast members that starred in the given film
     * @param crew An array of all crew members that worked on a given film
     * @param id   The movie ID
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean add(Cast[] cast, Crew[] crew, int id) {
          
        CreditsObject theCreditsObject = new CreditsObject(id, cast, crew); //cast and crew are arrays of casts and crews which are being stored here
        movieIDHashMap.set(Integer.valueOf(id), theCreditsObject);
                
        for (int i = 0; i < crew.length; i++){
            CrewWrapper theCrewWrapper = new CrewWrapper(id, crew[i]);
            crewHashMap.set(Integer.valueOf(theCrewWrapper.getCrew().getID()), theCrewWrapper); // adding the specific crew object, where the id is the unique id for that crew member
            //the key for the crewHashMap is the crew ID from Crew Object
        } 
        
        for (int i = 0; i < cast.length; i++){
            CastWrapper theCastWrapper = new CastWrapper(id, cast[i]);
            castHashMap.set(Integer.valueOf(theCastWrapper.getCast().getID()), theCastWrapper); 
            //this being .set will mean that multiple of the same Cast members will get over ridden
        } 

        
        
        
        // This is used to store unique crew IDs in the uniqueCrewIDHashMap.
        for (int i = 0; i < crew.length; i++){
            uniqueCrewIDHashMap.set(Integer.valueOf(crew[i].getID()), Integer.valueOf(crew[i].getID()));
        }

        // This is used to store unique cast IDs in the uniqueCastIDHashMap.
        for (int i = 0; i < cast.length; i++){
            uniqueCastIDHashMap.set(Integer.valueOf(cast[i].getID()), Integer.valueOf(cast[i].getID()));
        }

        // Adds all casts to the cast list.
        for (int i = 0; i < cast.length; i++){
            CastWrapper theCastWrapper = new CastWrapper(id, cast[i]);
            castWrapperArrayList.add(theCastWrapper);
        }

        // Add crewWrapper to the crewWrapperArrayList.
        for (int i = 0; i < crew.length; i++){
            CrewWrapper theCrewWrapper = new CrewWrapper(id, crew[i]);
            crewWrapperArrayList.add(theCrewWrapper);
        }
        
        creditsObjectArrayList.add(theCreditsObject);
        movieIDArrayList.add(Integer.valueOf(id));
        
        return true;
    }

    /**
     * Remove a given films data from the data structure
     * 
     * @param id The movie ID
     * @return TRUE if the data was removed, FALSE otherwise
     */
    @Override
    public boolean remove(int id) { // need to have a for loop to remove each crew
        
        CreditsObject theCreditsObject = movieIDHashMap.get(id);
        // Returns false if the creditsObject is null.
        if (theCreditsObject == null){
            return false;
        }
        Crew[] crewArray =  theCreditsObject.getCrew();
        // Removes all crewIDs from the crewHashMap.
        for (int i = 0; i < crewArray.length; i++){
            int crewID = crewArray[i].getID();
            crewHashMap.remove(Integer.valueOf(crewID));
        }

        Cast[] castArray =  theCreditsObject.getCast();
        // Removes all casts from the castHashMap.
        for (int i = 0; i < castArray.length; i++){
            int castID = castArray[i].getID();
            castHashMap.remove(Integer.valueOf(castID));
        }

        
        

        movieIDHashMap.remove(Integer.valueOf(id));

        
        creditsObjectArrayList.remove(theCreditsObject);
        movieIDArrayList.remove(Integer.valueOf(id));

        // Removes all cast wrapper from the cast wrapper list.
        for (int i = 0; i < castWrapperArrayList.size(); i ++){
            int movieID = castWrapperArrayList.get(i).getId();
            // Removes the cast wrapper from the cast wrapper list.
            if (movieID == id) castWrapperArrayList.removeIndex(i);
        }

        // Removes all movie wrapper from the list.
        for (int i = 0; i < crewWrapperArrayList.size(); i ++){
            int movieID = crewWrapperArrayList.get(i).getId();
            // Removes the index of the movie from crewWrapperArrayList.
            if (movieID == id) crewWrapperArrayList.removeIndex(i);
        }
        

        return true;
    }

    /**
     * Gets all the IDs for all films
     * 
     * @return An array of all film IDs
     */
    @Override
    public int[] getFilmIDs() {
          
        int[] primitiveIntArray = new int[movieIDArrayList.size()];
        // This is used to get the movie IDs in the movieIDArrayList.
        for (int i = 0; i < movieIDArrayList.size(); i++) {
            primitiveIntArray[i] = movieIDArrayList.get(i);
        }
        return primitiveIntArray;

    }

    /**
     * Gets all the films worked on by a given cast ID (not cast element ID)
     * 
     * @param castID The ID of the cast member to be found
     * @return An array of film IDs relating to all films worked on by the requested
     *         cast member. If the cast member cannot be found, then return null
     * 
     * 
     * 
     */
    @Override
    public int[] getFilmIDsFromCastID(int castID) { // we are assuming cast ID is unique because it is the only info given. The fact cast id 1 comes up so frequently is becuase that cas
          
        //There will be multiple entries of films in the hashmap for a castID
        PArrayList<Integer> filmIDArrayList = new PArrayList<Integer>();
        

        HashMap<Integer,CastWrapper> allCastHashMap = new HashMap<Integer,CastWrapper>(); //Hashmap of all Cast entries including duplicates
        // Adds all casts to the castHashMap.
        for(int i = 0; i < castWrapperArrayList.size(); i++){
            CastWrapper theCastWrapper = castWrapperArrayList.get(i);
            allCastHashMap.add(Integer.valueOf(theCastWrapper.getCast().getID()), theCastWrapper); 
        }

        PArrayList<CastWrapper> thisCastsWrapperArrayList = allCastHashMap.getAll(castID);

        // Returns the array of casts that are not casts to this cast list.
        if (thisCastsWrapperArrayList.size() == 0) return new int[0];

        // Adds all casts to the ArrayList.
        for (int i = 0; i < thisCastsWrapperArrayList.size(); i++){
            int filmID = thisCastsWrapperArrayList.get(i).getId();
            filmIDArrayList.add(filmID);
        }

        int[] primitiveIntArray = new int[filmIDArrayList.size()];
        // Copy filmIDArrayList to primitiveIntArray.
        for (int i = 0; i < filmIDArrayList.size(); i++) {
            primitiveIntArray[i] = filmIDArrayList.get(i);
        }
        return primitiveIntArray;

    }

    /**
     * Gets all the films worked on by a given crew ID (not crew element ID)
     * 
     * @param crewID The ID of the cast member to be found
     * @return An array of film IDs relating to all films worked on by the requested
     *         crew member. If the crew member cannot be found, then return null
     */
    @Override
    public int[] getFilmIDsFromCrewID(int crewID) {
          
        PArrayList<Integer> filmIDArrayList = new PArrayList<Integer>();
        

        HashMap<Integer,CrewWrapper> allCrewHashMap = new HashMap<Integer,CrewWrapper>(); //Hashmap of all Crew entries including duplicates
        // Add all crewWrapper to the HashMap.
        for(int i = 0; i < crewWrapperArrayList.size(); i++){
            CrewWrapper theCrewWrapper = crewWrapperArrayList.get(i);
            allCrewHashMap.add(Integer.valueOf(theCrewWrapper.getCrew().getID()), theCrewWrapper); 
        }

        PArrayList<CrewWrapper> thisCrewsWrapperArrayList = allCrewHashMap.getAll(crewID);

        // Returns the list of crewsWrapperArrayList. size 0.
        if (thisCrewsWrapperArrayList.size() == 0) return new int[0];
        //if (thisCrewsWrapperArrayList.size() == 0) return null;
        // Add filmID to the filmIDArrayList.
        for (int i = 0; i < thisCrewsWrapperArrayList.size(); i++){
            int filmID = thisCrewsWrapperArrayList.get(i).getId();
            filmIDArrayList.add(filmID);
        }

        int[] primitiveIntArray = new int[filmIDArrayList.size()];
        // Copy filmIDArrayList to primitiveIntArray.
        for (int i = 0; i < filmIDArrayList.size(); i++) {
            primitiveIntArray[i] = filmIDArrayList.get(i);
        }
        return primitiveIntArray;
        //return new int[0];
    }

    /**
     * Gets all the cast that worked on a given film
     * 
     * @param filmID The movie ID
     * @return An array of Cast objects for all people that worked on a requested
     *         film. If the film cannot be found, then return null
     */
    @Override
    public Cast[] getCast(int filmID) {
          
        CreditsObject theCreditsObject = movieIDHashMap.get(filmID);
        // Returns the credits object if any.
        if (theCreditsObject == null){
            return null;
        }
        
        return theCreditsObject.getCast();
    }

    /**
     * Gets all the cast that worked on a given film
     * 
     * @param filmID The movie ID
     * @return An array of Cast objects for all people that worked on a requested
     *         film. If the film cannot be found, then return null
     */
    @Override
    public Crew[] getCrew(int filmID) {
          
        CreditsObject theCreditsObject = movieIDHashMap.get(filmID);
        // Returns the credits object if any.
        if (theCreditsObject == null){
            return null;
        }
        
        return theCreditsObject.getCrew();
    }

    /**
     * Gets the number of cast that worked on a given film
     * 
     * @param filmID The movie ID
     * @return The number of cast member that worked on a given film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public int sizeOfCast(int filmID) {
          
        CreditsObject theCreditsObject = movieIDHashMap.get(filmID);
        // Returns the number of credits object if it is null or -1 if the creditsObject is null.
        if (theCreditsObject == null){
            return -1;
        }
        return theCreditsObject.getCast().length;
    }

    /**
     * Gets the number of crew that worked on a given film
     * 
     * @param filmID The movie ID
     * @return The number of crew member that worked on a given film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public int sizeofCrew(int filmID) {
          
        CreditsObject theCreditsObject = movieIDHashMap.get(filmID);
        // Returns the number of credits object if it is null or -1 if the creditsObject is null.
        if (theCreditsObject == null){
            return -1;
        }
        return theCreditsObject.getCrew().length;
    }

    /**
     * Gets the number of films stored in this data structure
     * 
     * @return The number of films in the data structure
     */
    @Override
    public int size() {
        return creditsObjectArrayList.size();
    }

    /**
     * Gets the cast name for a given cast ID
     * 
     * @param castID The ID of the cast member to be found
     * @return The name of the cast member for the given ID. If the ID is invalid,
     *         then null should be returned
     */
    @Override
    public String getCastName(int castID) {
          
        CastWrapper theCastWrapper = castHashMap.get(castID);
        // Returns the cast wrapper if any.
        if (theCastWrapper == null){
            return null;
        }
        return theCastWrapper.getCast().getName();
    }

    /**
     * Gets the crew name for a given crew ID
     * 
     * @param crewID The ID of the crew member to be found
     * @return The name of the crew member for the given ID. If the ID is invalid,
     *         then null should be returned
     */
    @Override
    public String getCrewName(int crewID) {
          
        CrewWrapper theCrewWrapper = crewHashMap.get(crewID);
        // Returns the CrewWrapper if any.
        if (theCrewWrapper == null){
            return null;
        }
        return theCrewWrapper.getCrew().getName();
    }

    /**
     * Gets a list of all unique cast IDs present in the data structure
     * 
     * @return An array of all unique cast IDs. If there are no cast IDs, then
     *         return an empty array
     */
    @Override
    public int[] getUniqueCastIDs() {
          
        PArrayList<Integer> castIDArrayList = uniqueCastIDHashMap.getAllValues();
        int[] primitiveIntArray = new int[castIDArrayList.size()];
        // Copies all the cast IDs in the list of cast IDs to the primitive int array.
        for (int i = 0; i < castIDArrayList.size(); i++) {
            primitiveIntArray[i] = castIDArrayList.get(i);
        }
        return primitiveIntArray;

    }

    /**
     * Gets a list of all unique crew IDs present in the data structure
     * 
     * @return An array of all unique crew IDs. If there are no crew IDs, then
     *         return an empty array
     */
    @Override
    public int[] getUniqueCrewIDs() {
          
        PArrayList<Integer> crewIDArrayList = uniqueCrewIDHashMap.getAllValues();
        int[] primitiveIntArray = new int[crewIDArrayList.size()];
        // Copy all the IDs in the crewIDArrayList to the primitive intArray.
        for (int i = 0; i < crewIDArrayList.size(); i++) {
            primitiveIntArray[i] = crewIDArrayList.get(i);
        }
        return primitiveIntArray;
    }

    /**
     * Get all the cast members that have the given string within their name
     * 
     * @param cast The string that needs to be found
     * @return An array of Cast objects of all cast members that have the requested
     *         string in their name
     */
    @Override
    public Cast[] findCast(String cast) {
          
        PArrayList<CastWrapper> castWrapperArrayList = castHashMap.getAllValues(); //could potentially have repeats
        System.out.println("castWrapperArrayList");
        System.out.println(castWrapperArrayList);
        PArrayList<Cast> castArrayList = new PArrayList<Cast>();
        // Adds the cast to the cast list.
        for (int i = 0; i < castWrapperArrayList.size(); i++){
            CastWrapper theCastWrapper = castWrapperArrayList.get(i);
            String name = theCastWrapper.getCast().getName();
            // Add cast to the castList.
            if (name.contains(cast)){
                castArrayList.add(theCastWrapper.getCast());
            }
        }
        Cast[] castArray = new Cast[castArrayList.size()];
        // Copies all cast elements from the castArrayList to the castArray.
        for (int i = 0; i < castArrayList.size(); i++) {
            castArray[i] = castArrayList.get(i);
        }
        return castArray;
    }

    /**
     * Get all the crew members that have the given string within their name
     * 
     * @param crew The string that needs to be found
     * @return An array of Crew objects of all crew members that have the requested
     *         string in their name
     */
    @Override
    public Crew[] findCrew(String crew) {
          
        PArrayList<CrewWrapper> crewWrapperArrayList = crewHashMap.getAllValues(); //could potentially have repeats
        PArrayList<Crew> crewArrayList = new PArrayList<Crew>();
        // Add crew to the list of crewWrapperList.
        for (int i = 0; i < crewWrapperArrayList.size(); i++){
            CrewWrapper theCrewWrapper = crewWrapperArrayList.get(i);
            String name = theCrewWrapper.getCrew().getName();
            // Add the crew to the crewList.
            if (name.contains(crew)){
                crewArrayList.add(theCrewWrapper.getCrew());
            }
        }
        Crew[] crewArray = new Crew[crewArrayList.size()];
        // Copy all elements from the list into the crewArray
        for (int i = 0; i < crewArrayList.size(); i++) {
            crewArray[i] = crewArrayList.get(i);
        }
        return crewArray;
    }

    /**
     * Finds all stars. A star is the following person: a star actor is
     * a cast member who have appeared in 3 or more movies, where each movie
     * has an average score of 4 or higher.
     * 
     * @param ratings The ratings for all films
     * @return An array of Cast IDs that are stars
     * 
     * not appeared in 3 or more movies that
     * 
     * It is having appeared in 3 or more movies with an average greater than 4
     */

    @Override
    public int[] findStarCastID(Ratings ratings) {
          
        // use average rating for each movie ID 
        PArrayList<CastWrapper> CastWrappers = castHashMap.getAllValues();;
        //This won't cover all of the castWrappers we need as duplicate cast on different movies is not there

        System.out.println("CastWrappers");
        System.out.println(CastWrappers); //fine
        PArrayList<Integer> result = new PArrayList<Integer>();

        PArrayList<RatingObject> uniqueRatingObjects = ratings.uniqueMovieHashMap.getAllValues(); //All movies in ratings in form of Ratings objects
        System.out.println("uniqueRatingObjects");
        System.out.println(uniqueRatingObjects); //fine
        PArrayList<RatingObject> fourPlusRatingObjects = new PArrayList<RatingObject>();

        // Add unique ratings to fourPlusRatingObjects if their rating is above 4.
        for (int i = 0; i < uniqueRatingObjects.size(); i ++){
            int movieID = uniqueRatingObjects.get(i).getMovieID();
            float averageRating = ratings.getMovieAverageRatings(movieID);
            // Add fourPlusRatingObjects to the list of unique rating objects.
            if (averageRating >= 4) fourPlusRatingObjects.add(uniqueRatingObjects.get(i));
        }
        //THe fourPlusRatingObjects have a Rating Object for each movie with an average rating above 4.0
        //We want to find out which of those movies the cast member played in
        //So we need the movies that the cast member played in so we need a hashmap of Cast Members

        HashMap<Integer,CastWrapper> allCastHashMap = new HashMap<Integer,CastWrapper>();
        // Adds all casts to the castHashMap.
        for(int i = 0; i < castWrapperArrayList.size(); i++){
            CastWrapper theCastWrapper = castWrapperArrayList.get(i);
            allCastHashMap.add(Integer.valueOf(theCastWrapper.getCast().getID()), theCastWrapper); 
        }
        
        //I am checking if there is 3 or more ratings linked to one movie but I need to be checking agianst one cast
        // This returns the number of star movies in the cast wrapper list.
        for (int i = 0; i < CastWrappers.size(); i++){ // for each unique cast member
            int currentCastID = CastWrappers.get(i).getCast().getID();
            PArrayList<CastWrapper> castMemberMovieWrappers = allCastHashMap.getAll(currentCastID);
            int countOfStarMovies = 0;

            // This counts the number of star movies in the cast member.
            for(int j = 0; j < castMemberMovieWrappers.size(); j++){  //for each Cast Wrapper in that the cast member 
                int castMemberMovieID = castMemberMovieWrappers.get(j).getId();
                // This counts the number of star movies in the list of all the movie rating objects.
                for (int k = 0; k < fourPlusRatingObjects.size(); k++){
                    int currentMovieID = fourPlusRatingObjects.get(k).getMovieID();
                    // Increments the count of star movies.
                    if (castMemberMovieID == currentMovieID){
                        countOfStarMovies++;
                    }

                }  
            }
            // Add the currentCastID to the result set.
            if (countOfStarMovies >= 3) result.add(Integer.valueOf(currentCastID));
            
        }
        System.out.println("result");
        System.out.println(result);

        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        System.out.println("primitiveIntArray");
        System.out.println(Arrays.toString(primitiveIntArray));
        return primitiveIntArray;
    }

    /**
     * Finds all superstars. A superstar is the following person: a star actor is
     * also a superstar if they have played in at least two movies with another star
     * actor.
     * 
     * @param ratings The ratings for all films
     * @return An array of Cast IDs that are super stars
     */
    @Override
    public int[] findSuperStarCastID(Ratings ratings) {
          
        int[] arrayOfStarCastID = findStarCastID(ratings);
        PArrayList<Integer> result = new PArrayList<Integer>();

        PArrayList<RatingObject> uniqueRatingObjects = ratings.uniqueMovieHashMap.getAllValues(); //All movies in ratings in form of Ratings objects

        HashMap<Integer,CastWrapper> allCastHashMap = new HashMap<Integer,CastWrapper>();
        // Adds all casts to the castHashMap.
        for(int i = 0; i < castWrapperArrayList.size(); i++){
            CastWrapper theCastWrapper = castWrapperArrayList.get(i);
            allCastHashMap.add(Integer.valueOf(theCastWrapper.getCast().getID()), theCastWrapper); 
        }

        HashMap<Integer,Integer> allCastMovieIDsHashMap = new HashMap<Integer,Integer>();
        // This is used to add cast movies to the map.
        for(int i = 0; i < castWrapperArrayList.size(); i++){
            CastWrapper theCastWrapper = castWrapperArrayList.get(i);
            allCastMovieIDsHashMap.add(Integer.valueOf(theCastWrapper.getCast().getID()), Integer.valueOf(theCastWrapper.getId())); 
        }

        
        //for each starActor we can loop through their movies and see how many they hare
        // this is the star cast members of the star cast members
        for(int i = 0; i < arrayOfStarCastID.length; i++){//for each star cast member We:

            int commonMovies = 0;
            int Star1CastID = arrayOfStarCastID[i];
            PArrayList<Integer> star1CastWrappersMovies = allCastMovieIDsHashMap.getAll(Star1CastID); // this the star cast members movies, we then see the movies for each other star cast member 
            // Find the common movies in the list of all the CastWrappers in the list of star2CastWrappers.
            for (int j = 0; j < arrayOfStarCastID.length; j++){ // 
                int Star2CastID = arrayOfStarCastID[j];
                PArrayList<Integer> star2CastWrappersMovies = allCastMovieIDsHashMap.getAll(Star2CastID);
                PArrayList<Integer> intersection = star1CastWrappersMovies.intersection(star2CastWrappersMovies);
                // This increments the commonMovies count of movies.
                if (intersection.size() >= 1) commonMovies++;
            }
            // This is used to add star actor to the result set.
            if (commonMovies >=3){ //3 instead of 2 as this includes the star actor being in a movie with themselves
                result.add(Star1CastID);
            }
        }

        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result set.
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        System.out.println("primitiveIntArray");
        System.out.println(Arrays.toString(primitiveIntArray));
        return primitiveIntArray;
    }

    /**
     * Finds the distance between cast members A and B, by looking at common cast
     * members in films. For example, if A and B were in different movies, but both
     * started in a movie with cast member C, then there distance would be 1.
     * 
     * @param castIDA The starting cast member
     * @param castIDB The finishing cast member
     * @return If there is no connection, then return an empty array. If castIDA ==
     *         castIDB, then return an array containing ONLY castIDB. If there is a
     *         path from castIDA to castIDB, then all cast IDs in the path should be
     *         listed in order in the returned array, including castIDB. In the
     *         above example, the array should return {castIDC, castIDB}.
     */
    @Override
    public int[] findDistance(int castIDA, int castIDB) {
         // Create a HashMap to store the graph
        HashMap<Integer, PArrayList<Integer>> theGraph = new HashMap<>();

        // Build the theGraph
        // This is used to create the theGraph of all casts in the graph.
        for (int k = 0; k <creditsObjectArrayList.size(); k++) {
            CreditsObject creditsObject = creditsObjectArrayList.get(k);
            Cast[] cast = creditsObject.getCast();
            // This is used to create the cast graph.
            for (int i = 0; i < cast.length; i++) {
                int castID1 = cast[i].getID();
                // Sets the graph for the castID1 to a new PArrayList of integers.
                if (!theGraph.containsKey(castID1)) {
                    theGraph.set(castID1, new PArrayList<Integer>());
                }
                // This is used to create the cast graph.
                for (int j = i + 1; j < cast.length; j++) {
                    int castID2 = cast[j].getID();
                    // Sets the graph for the castID2 to a new PArrayList of integers.
                    if (!theGraph.containsKey(castID2)) {
                        theGraph.set(castID2, new PArrayList<Integer>());
                    }
                    theGraph.get(castID1).add(castID2);
                    theGraph.get(castID2).add(castID1);
                }
            }
        }

        
        // Finding the shortest path between A and B using breath first Search
        Queue<Integer> queue = new Queue<Integer>(100000);
        HashMap<Integer, Integer> distance = new HashMap<>();
        HashMap<Integer, Integer> theParent = new HashMap<>();
        queue.enqueue(castIDA);
        distance.set(castIDA, 0);
        theParent.set(castIDA, -1);
        boolean found = false;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (current == castIDB) {
                found = true;
                break;
            }
            PArrayList<Integer> neighbors = theGraph.get(current);
            int numNeighbors = neighbors.size();
            for (int i = 0; i < numNeighbors; i++) {
                int neighbor = neighbors.get(i);
                if (!distance.containsKey(neighbor)) {
                    //if two cast members are neighbours
                    distance.set(neighbor, distance.get(current) + 1);
                    theParent.set(neighbor, current);
                    queue.enqueue(neighbor);
                }
            }
        }


        // Build the path from castIDA to castIDB
        if (found) {
            PArrayList<Integer> path = new PArrayList<>();
            int node = castIDB;
            while (node != -1) {
                path.add(node);
                node = theParent.get(node);
            }
            path.reverse();
            int[] result = new int[path.size()];
            for (int i = 0; i < result.length; i++) {
                result[i] = path.get(i);
            }
            return result;
        } else if (castIDA == castIDB) {
            return new int[]{castIDA};
        } else {
            return new int[0];
        }


    }
}




