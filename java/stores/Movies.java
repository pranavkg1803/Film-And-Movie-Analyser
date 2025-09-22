
package stores;

import java.util.Calendar;

import interfaces.IMovies;
import structures.*;
import stores.*;

public class Movies implements IMovies {

    HashMap<Integer,MovieObject> idHashMap;
    HashMap<Integer,CollectionObject> collectionHashMap;
    HashMap<Integer,MovieObject> companiesHashMap;
    HashMap<Integer,MovieObject> countriesHashMap;
    PArrayList<MovieObject> theMovieObjectArrayList;

    /**
     * The constructor for the Movies data store. This is where you should
     * initialise your data structures.
     */
    public Movies() {
        idHashMap               = new HashMap<Integer,MovieObject>(1790);
        collectionHashMap       = new HashMap<Integer,CollectionObject>(1790);
        companiesHashMap        = new HashMap<Integer,MovieObject>(1790);
        countriesHashMap        = new HashMap<Integer,MovieObject>(1790);
        theMovieObjectArrayList = new PArrayList<MovieObject>();
    }

    /**
     * Adds data about a film to the data structure
     * 
     * @param id               The unique ID for the film
     * @param title            The English title of the film
     * @param originalTitle    The original language title of the film
     * @param overview         An overview of the film
     * @param tagline          The tagline for the film (empty string if there is no
     *                         tagline)
     * @param status           Current status of the film
     * @param genres           An array of Genre objects related to the film
     * @param release          The release date for the film
     * @param budget           The budget of the film in US Dollars
     * @param revenue          The revenue of the film in US Dollars
     * @param languages        An array of ISO 639 language codes for the film
     * @param originalLanguage An ISO 639 language code for the original language of
     *                         the film
     * @param runtime          The runtime of the film in minutes
     * @param homepage         The URL to the homepage of the film
     * @param adult            Whether the film is an adult film
     * @param video            Whether the film is a "direct-to-video" film
     * @param poster           The unique part of the URL of the poster (empty if
     *                         the URL is not known)
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    
    // Adds a new movie object.
    public boolean add(int id, String title, String originalTitle, String overview, String tagline, String status,
            Genre[] genres, Calendar release, long budget, long revenue, String[] languages, String originalLanguage,
            double runtime, String homepage, boolean adult, boolean video, String poster) {
        
        
        MovieObject theMovieObject = new MovieObject(adult, budget, -1, genres, homepage, id, "", originalLanguage, originalTitle, overview, 0.0f, poster, null, null, release, revenue, runtime, languages, status, tagline, title, video, 0.0f, 0);
        idHashMap.add(Integer.valueOf(id), theMovieObject);
        theMovieObjectArrayList.add(theMovieObject);
        return true;
        
    }

    /**
     * Removes a film from the data structure, and any data
     * added through this class related to the film
     * 
     * @param id The film ID
     * @return TRUE if the film has been removed successfully, FALSE otherwise
     */
    @Override
    public boolean remove(int id) {
        
        idHashMap.remove(Integer.valueOf(id));
        return idHashMap.remove(Integer.valueOf(id));
    }

    /**
     * Finds the film IDs of all films released within a given range. If a film is
     * released either on the start or end dates, then that film should not be
     * included
     * 
     * @param start The start point of the range of dates
     * @param end   The end point of the range of dates
     * @return An array of film IDs that were released between start and end
     */
    @Override
    public int[] getAllIDsReleasedInRange(Calendar start, Calendar end) {
         
        PArrayList<Integer> result = new  PArrayList<Integer>();
        
        for (int i = 0; i < theMovieObjectArrayList.size(); i++){
            Calendar dateOfRelease = theMovieObjectArrayList.get(i).getReleaseDate();
            // This is used to check if the date of release is within the given release boundry.
            if ((dateOfRelease.compareTo(start) > 0) && (dateOfRelease.compareTo(end) < 0)) result.add(theMovieObjectArrayList.get(i).getId());

        }
        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result arrayList
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        return primitiveIntArray;
    }

    /**
     * Finds the film IDs of all films released within a given range and within a
     * given range of budget. If a film is
     * released either on the start or end dates, then that film should not be
     * included. If a film has a budgets exactly the same as the lower or upper
     * bounds, then this film should not be included
     * 
     * @param start       The start point of the range of dates
     * @param end         The end point of the range of dates
     * @param lowerBudget The lowest bound of the range for budgets
     * @param upperBudget The upper bound of the range of budgets
     * @return An array of film IDs that were released between start and end, and
     *         had a budget between lowerBudget and upperBudget
     */
    @Override
    public int[] getAllIDsReleasedInRangeAndBudget(Calendar start, Calendar end, long lowerBudget, long upperBudget) {
         
        PArrayList<Integer> result = new  PArrayList<Integer>();
        for (int i = 0; i < theMovieObjectArrayList.size(); i++){
            Calendar dateOfRelease = theMovieObjectArrayList.get(i).getReleaseDate();
            long budget = theMovieObjectArrayList.get(i).getBudget();
            // This method is used to check if the budget is within the budget boundries given.
            if ((dateOfRelease.compareTo(start) > 0) && (dateOfRelease.compareTo(end) < 0)
                 && (budget > lowerBudget) && (budget < upperBudget)){
                result.add(theMovieObjectArrayList.get(i).getId());
            } 
        }
        int[] primitiveIntArray = new int[result.size()];
        // Sets the primitive int array to the result of the result arrayList.
        for (int i = 0; i < result.size(); i++) {
            primitiveIntArray[i] = result.get(i);
        }
        return primitiveIntArray;
    }

    /**
     * Gets the title of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The title of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getTitle(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getTitle();
        return result;
    }

    /**
     * Gets the original title of a particular film, given the ID number of that
     * film
     * 
     * @param id The movie ID
     * @return The original title of the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public String getOriginalTitle(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getOriginalTitle();
        return result;
        
    }

    /**
     * Gets the overview of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The overview of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getOverview(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getOverview();
        return result;
    }

    /**
     * Gets the tagline of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The tagline of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getTagline(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getTagline();
        return result;
    }

    /**
     * Gets the status of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The status of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getStatus(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getStatus();
        return result;
    }

    /**
     * Gets the genres of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The genres of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public Genre[] getGenres(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        Genre[] result = theMovieObject.getGenres();
        return result;
    }

    /**
     * Gets the release date of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The release date of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public Calendar getRelease(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        Calendar result = theMovieObject.getReleaseDate();
        return result;
    }

    /**
     * Gets the budget of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The budget of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public long getBudget(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return -1;
        }

        long result = theMovieObject.getBudget();
        return result;
    }

    /**
     * Gets the revenue of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The revenue of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public long getRevenue(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return -1;
        }
        long result = theMovieObject.getRevenue();
        return result;
    }

    /**
     * Gets the languages of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The languages of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public String[] getLanguages(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String[] result = theMovieObject.getSpokenLanguages();
        return result;
    }

    /**
     * Gets the original language of a particular film, given the ID number of that
     * film
     * 
     * @param id The movie ID
     * @return The original language of the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public String getOriginalLanguage(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getOriginalLanguage();
        return result;
    }

    /**
     * Gets the runtime of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The runtime of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public double getRuntime(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return -1;
        }
        double result = theMovieObject.getRuntime();
        return result;
    }

    /**
     * Gets the homepage of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The homepage of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getHomepage(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getHomepage();
        return result;
    }

    /**
     * Gets weather a particular film is classed as "adult", given the ID number of
     * that film
     * 
     * @param id The movie ID
     * @return The "adult" status of the requested film. If the film cannot be
     *         found, then return false
     */
    @Override
    public boolean getAdult(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return false;
        }
        boolean result = theMovieObject.getAdult();
        return result;
    }

    /**
     * Gets weather a particular film is classed as "direct-to-video", given the ID
     * number of that film
     * 
     * @param id The movie ID
     * @return The "direct-to-video" status of the requested film. If the film
     *         cannot be found, then return false
     */
    @Override
    public boolean getVideo(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return false;
        }
        boolean result = theMovieObject.getVideo();
        return result;
    }

    /**
     * Gets the poster URL of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The poster URL of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public String getPoster(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object exists.
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getPosterPath();
        return result;
    }

    /**
     * Sets the average IMDb score and the number of reviews used to generate this
     * score, for a particular film
     * 
     * @param id          The movie ID
     * @param voteAverage The average score on IMDb for the film
     * @param voteCount   The number of reviews on IMDb that were used to generate
     *                    the average score for the film
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean setVote(int id, double voteAverage, int voteCount) {

        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // Returns false if the movie object is null.
        if (theMovieObject == null){
            return false;
        }

        theMovieObject.setVoteAverage(voteAverage);
        theMovieObject.setVoteCount(voteCount);
        return true;
    }

    /**
     * Gets the average score for IMDb reviews of a particular film, given the ID
     * number of that film
     * 
     * @param id The movie ID
     * @return The average score for IMDb reviews of the requested film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public double getVoteAverage(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object is null, meaning there is no movie entry for this id
        if (theMovieObject == null){
            return -1;
        }
        double result = theMovieObject.getVoteAverage();
        // Returns -1 if the result is -0. 1, meaning that the vote average was never set.
        if (result == -0.1){
            return -1;
        } 
        

        return result;
    }

    /**
     * Gets the amount of IMDb reviews used to generate the average score of a
     * particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The amount of IMDb reviews used to generate the average score of the
     *         requested film. If the film cannot be found, then return -1
     */
    @Override
    public int getVoteCount(int id) {
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        // checks if the movie object is null, meaning there is no movie entry for this id
        if (theMovieObject == null){
            return -1;
        }
        int result = theMovieObject.getVoteCount();
        if (result == -1){
            return -1;
        } 

        return result;
    }

    /**
     * Adds a given film to a collection. The collection is required to have an ID
     * number, a name, and a URL to a poster for the collection
     * 
     * @param filmID                 The movie ID
     * @param collectionID           The collection ID
     * @param collectionName         The name of the collection
     * @param collectionPosterPath   The URL where the poster can
     *                               be found
     * @param collectionBackdropPath The URL where the backdrop can
     *                               be found
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean addToCollection(int filmID, int collectionID, String collectionName, String collectionPosterPath, String collectionBackdropPath) {
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(filmID));
        // Returns false if the movie object is null and there was no entry for this filmID
        // Returns false if the movie object is null.
        if (theMovieObject == null){
            return false;
        }
        theMovieObject.setCollectionID(collectionID);
        idHashMap.set(Integer.valueOf(filmID), theMovieObject);
        CollectionObject theCollectionObject = new CollectionObject(filmID, collectionID, collectionName, collectionPosterPath, collectionBackdropPath);
        // collection object with the relevant information in stored in the collectionHashMap.
        collectionHashMap.add(Integer.valueOf(collectionID), theCollectionObject);

        return true;
    }

    /**
     * Gets the name of a given collection
     * 
     * @param collectionID The collection ID
     * @return The name of the collection. If the collection cannot be found, then
     *         return null
     */
    @Override
    public String getCollectionName(int collectionID) {
         
        CollectionObject theCollectionObject = collectionHashMap.get(Integer.valueOf(collectionID));
        // Returns the name from the collection object that this collection id is associated with.
        if (theCollectionObject == null){
            return null;
        }
        String result = theCollectionObject.getCollectionName();
        return result;

    }

    /**
     * Gets the poster URL for a given collection
     * 
     * @param collectionID The collection ID
     * @return The poster URL of the collection. If the collection cannot be found,
     *         then return null
     */
    @Override
    public String getCollectionPoster(int collectionID) {
         
        CollectionObject theCollectionObject = collectionHashMap.get(Integer.valueOf(collectionID));
        // Returns the poster from the collection object that this collection id is associated with.
        if (theCollectionObject == null){
            return null;
        }
        String result = theCollectionObject.getCollectionPosterPath();
        return result;
    }

    /**
     * Gets the backdrop URL for a given collection
     * 
     * @param collectionID The collection ID
     * @return The backdrop URL of the collection. If the collection cannot be
     *         found, then return null
     */
    @Override
    public String getCollectionBackdrop(int collectionID) {
         
        CollectionObject theCollectionObject = collectionHashMap.get(Integer.valueOf(collectionID));
        // Returns the backDrop from the collection object that this collection id is associated with.
        if (theCollectionObject == null){
            return null;
        }
        String result = theCollectionObject.getCollectionBackdropPath();
        return result;
        
    }

    /**
     * Gets the collection ID of a given film
     * 
     * @param filmID The movie ID
     * @return The collection ID for the requested film. If the film cannot be
     *         found, then return -1
     */
    @Override
    public int getCollectionID(int filmID) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(filmID));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return -1;
        }
        int result = theMovieObject.getCollectionID();
        return result;
    }

    /**
     * Sets the IMDb ID for a given film
     * 
     * @param filmID The movie ID
     * @param imdbID The IMDb ID
     * @return TRUE if the data able to be set, FALSE otherwise
     */
    @Override
    public boolean setIMDB(int filmID, String imdbID) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(filmID));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return false;
        }

        theMovieObject.setImdb_id(imdbID);

        return true;
    }

    /**
     * Gets the IMDb ID for a given film
     * 
     * @param filmID The movie ID
     * @return The IMDb ID for the requested film. If the film cannot be found,
     *         return null
     */
    @Override
    public String getIMDB(int filmID) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(filmID));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return null;
        }
        String result = theMovieObject.getImdb_id();
        return result;
    }

    /**
     * Sets the popularity of a given film
     * 
     * @param id         The movie ID
     * @param popularity The popularity of the film
     * @return TRUE if the data able to be set, FALSE otherwise
     */
    @Override
    public boolean setPopularity(int id, double popularity) {  

        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return false;
        }
        theMovieObject.setPopularity(popularity);
        return true;
    }
    

    /**
     * Gets the popularity of a given film
     * 
     * @param id The movie ID
     * @return The popularity value of the requested film. If the film cannot be
     *         found, then return -1
     */
    @Override
    public double getPopularity(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return -1;
        }
        double result = theMovieObject.getPopularity();
        return result;
    }

    /**
     * Adds a production company to a given film
     * 
     * @param id      The movie ID
     * @param company A Company object that represents the details on a production
     *                company
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean addProductionCompany(int id, Company company) {
        //
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        //checks that there is an entry of movieObject for the filmID
        if (theMovieObject == null){
            return false;
        }

        MovieObject theCompanyObject = new MovieObject();
        theCompanyObject.setProductionCompanies(company);
        //company object with updated production companies values in inserted into the companiesHashMap
        companiesHashMap.add(Integer.valueOf(id), theCompanyObject);
        return true;
    }

    /**
     * Adds a production country to a given film
     * 
     * @param id      The movie ID
     * @param country A ISO 3166 string containing the 2-character country code
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean addProductionCountry(int id, String country) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        if (theMovieObject == null){
            return false;
        }
        MovieObject theCountryObject = new MovieObject();
        theCountryObject.setProductionCountries(country);
        //country object with updated production companies values in inserted into the countriesHashMap
        countriesHashMap.add(Integer.valueOf(id), theCountryObject);
        return true;
    }

    /**
     * Gets all the production companies for a given film
     * 
     * @param id The movie ID
     * @return An array of Company objects that represent all the production
     *         companies that worked on the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public Company[] getProductionCompanies(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        //check if the id relates to a null movie entry.
        if (theMovieObject == null){
            return null;
        }
        PArrayList<MovieObject> movieObjectArrayList = companiesHashMap.getAll(id);
        // for every production company that has a key of id, will be iterated through
        Company[] companyArray = new Company[movieObjectArrayList.size()];
        for (int i = 0; i<movieObjectArrayList.size(); i++){
            //the values in the arrayList (specifically production companies) are inserted into an array.
            companyArray[i] = movieObjectArrayList.get(i).getProductionCompanies();
        }
        return companyArray;
    }

    /**
     * Gets all the production companies for a given film
     * 
     * @param id The movie ID
     * @return An array of Strings that represent all the production countries (in
     *         ISO 3166 format) that worked on the requested film. If the film
     *         cannot be found, then return null
     */
    @Override
    public String[] getProductionCountries(int id) {
         
        MovieObject theMovieObject = idHashMap.get(Integer.valueOf(id));
        //check if the id relates to a null movie entry.
        if (theMovieObject == null){
            return null;
        }
        PArrayList<MovieObject> movieObjectArrayList = countriesHashMap.getAll(id);
         // for every production country that has a key of id, will be iterated through
        String[] countryArray = new String[movieObjectArrayList.size()];
        for (int i = 0; i<movieObjectArrayList.size(); i++){
            countryArray[i] = movieObjectArrayList.get(i).getProductionCountries();
        }
        return countryArray;
    }

    /**
     * States the number of movies stored in the data structure
     * 
     * @return The number of movies stored in the data structure
     */
    @Override
    public int size() {
        return theMovieObjectArrayList.size();
    }

    /**
     * Produces a list of movie IDs that have the search term in their title,
     * original title or their overview
     * 
     * @param searchTerm The term that needs to be checked
     * @return An array of movie IDs that have the search term in their title,
     *         original title or their overview. If no movies have this search term,
     *         then an empty array should be returned
     */
    @Override
    public int[] findFilms(String searchTerm) {
         
        int count = 0;

        // This counts the number of movies contain the search term
        for (int i = 0; i < theMovieObjectArrayList.size(); i++){
            MovieObject current = theMovieObjectArrayList.get(i);
            if (current.getOriginalTitle().contains(searchTerm) ){
                count++;
            } else if (current.getTitle().contains(searchTerm) ) {
                count++;
            } else if (current.getOverview().contains(searchTerm) ) {
                count++;
            }
        }


        int resultCounter = 0;
        int[] result = new int[count];
        // This will return the movie objects that contain the search term.
        for (int i = 0; i < theMovieObjectArrayList.size(); i++){
            MovieObject current = theMovieObjectArrayList.get(i);
            if (current.getOriginalTitle().contains(searchTerm) ){
                result[resultCounter] = current.getId();
                resultCounter++;
            } else if (current.getTitle().contains(searchTerm) ) {
                result[resultCounter] = current.getId();
                resultCounter++;
            } else if (current.getOverview().contains(searchTerm) ) {
                result[resultCounter] = current.getId();
                resultCounter++;
            }
            
        }

        return result;
    }
}
