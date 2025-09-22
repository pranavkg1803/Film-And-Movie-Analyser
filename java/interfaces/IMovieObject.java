package interfaces;
import java.lang.Comparable;
import java.util.Calendar;
import stores.*;


public interface IMovieObject{

    public boolean isAdult();

    public boolean getAdult();

    public void setAdult(boolean adult);

    public long getBudget();

    public void setBudget(long budget);

    public void setCollectionID(int collectionID);

    public int getCollectionID();

    public Genre[] getGenres();

    public void setGenres(Genre[] genres) ;

    public String getHomepage();

    public void setHomepage(String homepage);

    public int getId() ;

    public void setId(int id) ;

    public String getImdb_id();

    public void setImdb_id(String imdb_id);

    public String getOriginalLanguage();

    public void setOriginalLanguage(String originalLanguage);

    public String getOriginalTitle();

    public void setOriginalTitle(String originalTitle);

    public String getOverview() ;

    public void setOverview(String overview);

    public double getPopularity() ;

    public void setPopularity(double popularity);

    public String getPosterPath();

    public void setPosterPath(String posterPath) ;

    public Company getProductionCompanies();

    public void setProductionCompanies(Company productionCompanies);

    public String getProductionCountries();

    public void setProductionCountries(String productionCountries);

    public Calendar getReleaseDate();

    public void setReleaseDate(Calendar releaseDate);

    public long getRevenue() ;

    public void setRevenue(long revenue) ;

    public double getRuntime();

    public void setRuntime(double runtime);

    public String[] getSpokenLanguages();

    public void setSpokenLanguages(String[] spokenLanguages);

    public String getStatus() ;

    public void setStatus(String status) ;

    public String getTagline();

    public void setTagline(String tagline);

    public String getTitle();

    public void setTitle(String title);

    public boolean isVideo();

    public boolean getVideo();

    public void setVideo(boolean video);

    public double getVoteAverage();

    public void setVoteAverage(double voteAverage);

    public int getVoteCount();

    public void setVoteCount(int voteCount);

    public MovieObject adult(boolean adult);

    public MovieObject budget(long budget);

    public MovieObject collectionID(int collectionID);

    public MovieObject genres(Genre[] genres);

    public MovieObject homepage(String homepage);

    public MovieObject id(int id);

    public MovieObject imdb_id(String imdb_id);

    public MovieObject originalLanguage(String originalLanguage);

    public MovieObject originalTitle(String originalTitle) ;

    public MovieObject overview(String overview);

    public MovieObject popularity(double popularity);

    public MovieObject posterPath(String posterPath);

    public MovieObject productionCompanies(Company productionCompanies);

    public MovieObject productionCountries(String productionCountries);

    public MovieObject releaseDate(Calendar releaseDate);

    public MovieObject revenue(long revenue);

    public MovieObject runtime(double runtime);

    public MovieObject spokenLanguages(String[] spokenLanguages);

    public MovieObject status(String status);

    public MovieObject tagline(String tagline);

    public MovieObject title(String title);

    public MovieObject video(boolean video);

    public MovieObject voteAverage(double voteAverage);

    public MovieObject voteCount(int voteCount);



}

