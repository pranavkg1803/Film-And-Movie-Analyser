package stores;
import java.util.Calendar;
import java.util.Objects;
import stores.*;

import interfaces.IMovieObject;
import java.util.Comparator;

public class MovieObject implements interfaces.IMovieObject {

    private boolean adult = false;
    private long budget = 0L;
    private int collectionID = -1;
    private Genre[] genres = null;
    private String homepage = "";
    private int id = -1;
    private String imdb_id = "";
    private String originalLanguage = "";
    private String originalTitle = "";
    private String overview = "";
    private double popularity = 0.0;
    private String posterPath = "";
    private Company productionCompanies = null;
    private String productionCountries = "";
    private Calendar releaseDate = null;
    private long revenue = 0L;
    private double runtime = 0.0;
    private String[] spokenLanguages = null;
    private String status = "";
    private String tagline = "";
    private String title = "";
    private boolean video = false;
    private double voteAverage = -0.1;
    private int voteCount = -1;
    

   














    public MovieObject() {
    }

    public MovieObject(boolean adult, long budget, int collectionID, Genre[] genres, String homepage, int id, String imdb_id, String originalLanguage, String originalTitle, String overview, double popularity, String posterPath, Company productionCompanies, String productionCountries, Calendar releaseDate, long revenue, double runtime, String[] spokenLanguages, String status, String tagline, String title, boolean video, double voteAverage, int voteCount) {
        this.adult = adult;
        this.budget = budget;
        this.collectionID = collectionID;
        this.genres = genres;
        this.homepage = homepage;
        this.id = id;
        this.imdb_id = imdb_id;
        this.originalLanguage = originalLanguage;
        this.originalTitle = originalTitle;
        this.overview = overview;
        this.popularity = popularity;
        this.posterPath = posterPath;
        this.productionCompanies = productionCompanies;
        this.productionCountries = productionCountries;
        this.releaseDate = releaseDate;
        this.revenue = revenue;
        this.runtime = runtime;
        this.spokenLanguages = spokenLanguages;
        this.status = status;
        this.tagline = tagline;
        this.title = title;
        this.video = video;
        this.voteAverage = voteAverage;
        this.voteCount = voteCount;
    }

    public boolean isAdult() {
        return this.adult;
    }

    public boolean getAdult() {
        return this.adult;
    }

    public void setAdult(boolean adult) {
        this.adult = adult;
    }

    public long getBudget() {
        return this.budget;
    }

    public void setCollectionID(int collectionID) {
        this.collectionID = collectionID;
    }

    public int getCollectionID() {
        return this.collectionID;
    }

    public void setBudget(long budget) {
        this.budget = budget;
    }

    public Genre[] getGenres() {
        return this.genres;
    }

    public void setGenres(Genre[] genres) {
        this.genres = genres;
    }

    public String getHomepage() {
        return this.homepage;
    }

    public void setHomepage(String homepage) {
        this.homepage = homepage;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImdb_id() {
        return this.imdb_id;
    }

    public void setImdb_id(String imdb_id) {
        this.imdb_id = imdb_id;
    }

    public String getOriginalLanguage() {
        return this.originalLanguage;
    }

    public void setOriginalLanguage(String originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    public String getOriginalTitle() {
        return this.originalTitle;
    }

    public void setOriginalTitle(String originalTitle) {
        this.originalTitle = originalTitle;
    }

    public String getOverview() {
        return this.overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public double getPopularity() {
        return this.popularity;
    }

    public void setPopularity(double popularity) {
        this.popularity = popularity;
    }

    public String getPosterPath() {
        return this.posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public Company getProductionCompanies() {
        return this.productionCompanies;
    }

    public void setProductionCompanies(Company productionCompanies) {
        this.productionCompanies = productionCompanies;
    }

    public String getProductionCountries() {
        return this.productionCountries;
    }

    public void setProductionCountries(String productionCountries) {
        this.productionCountries = productionCountries;
    }

    public Calendar getReleaseDate() {
        return this.releaseDate;
    }

    public void setReleaseDate(Calendar releaseDate) {
        this.releaseDate = releaseDate;
    }

    public long getRevenue() {
        return this.revenue;
    }

    public void setRevenue(long revenue) {
        this.revenue = revenue;
    }

    
    public double getRuntime() {
        return this.runtime;
    }

    public void setRuntime(double runtime) {
        this.runtime = runtime;
    }

    public String[] getSpokenLanguages() {
        return this.spokenLanguages;
    }

    public void setSpokenLanguages(String[] spokenLanguages) {
        this.spokenLanguages = spokenLanguages;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTagline() {
        return this.tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVideo() {
        return this.video;
    }

    public boolean getVideo() {
        return this.video;
    }

    public void setVideo(boolean video) {
        this.video = video;
    }

    public double getVoteAverage() {
        return this.voteAverage;
    }

    public void setVoteAverage(double voteAverage) {
        this.voteAverage = voteAverage;
    }

    public int getVoteCount() {
        return this.voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public MovieObject adult(boolean adult) {
        setAdult(adult);
        return this;
    }

    public MovieObject budget(long budget) {
        setBudget(budget);
        return this;
    }

    public MovieObject collectionID(int collectionID) {
        setCollectionID(collectionID);
        return this;
    }

    public MovieObject genres(Genre[] genres) {
        setGenres(genres);
        return this;
    }

    public MovieObject homepage(String homepage) {
        setHomepage(homepage);
        return this;
    }

    public MovieObject id(int id) {
        setId(id);
        return this;
    }

    public MovieObject imdb_id(String imdb_id) {
        setImdb_id(imdb_id);
        return this;
    }

    public MovieObject originalLanguage(String originalLanguage) {
        setOriginalLanguage(originalLanguage);
        return this;
    }

    public MovieObject originalTitle(String originalTitle) {
        setOriginalTitle(originalTitle);
        return this;
    }

    public MovieObject overview(String overview) {
        setOverview(overview);
        return this;
    }

    public MovieObject popularity(double popularity) {
        setPopularity(popularity);
        return this;
    }

    public MovieObject posterPath(String posterPath) {
        setPosterPath(posterPath);
        return this;
    }

    public MovieObject productionCompanies(Company productionCompanies) {
        setProductionCompanies(productionCompanies);
        return this;
    }

    public MovieObject productionCountries(String productionCountries) {
        setProductionCountries(productionCountries);
        return this;
    }

    public MovieObject releaseDate(Calendar releaseDate) {
        setReleaseDate(releaseDate);
        return this;
    }

    public MovieObject revenue(long revenue) {
        setRevenue(revenue);
        return this;
    }

    public MovieObject runtime(double runtime) {
        setRuntime(runtime);
        return this;
    }

    public MovieObject spokenLanguages(String[] spokenLanguages) {
        setSpokenLanguages(spokenLanguages);
        return this;
    }

    public MovieObject status(String status) {
        setStatus(status);
        return this;
    }

    public MovieObject tagline(String tagline) {
        setTagline(tagline);
        return this;
    }

    public MovieObject title(String title) {
        setTitle(title);
        return this;
    }

    public MovieObject video(boolean video) {
        setVideo(video);
        return this;
    }

    public MovieObject voteAverage(double voteAverage) {
        setVoteAverage(voteAverage);
        return this;
    }

    public MovieObject voteCount(int voteCount) {
        setVoteCount(voteCount);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof MovieObject)) {
            return false;
        }
        MovieObject movieObject = (MovieObject) o;
        return adult == movieObject.adult && budget == movieObject.budget && Objects.equals(genres, movieObject.genres) && Objects.equals(homepage, movieObject.homepage) && id == movieObject.id && Objects.equals(imdb_id, movieObject.imdb_id) && Objects.equals(originalLanguage, movieObject.originalLanguage) && Objects.equals(originalTitle, movieObject.originalTitle) && Objects.equals(overview, movieObject.overview) && popularity == movieObject.popularity && Objects.equals(posterPath, movieObject.posterPath) && Objects.equals(productionCompanies, movieObject.productionCompanies) && Objects.equals(productionCountries, movieObject.productionCountries) && Objects.equals(releaseDate, movieObject.releaseDate) && revenue == movieObject.revenue && runtime == movieObject.runtime && Objects.equals(spokenLanguages, movieObject.spokenLanguages) && Objects.equals(status, movieObject.status) && Objects.equals(tagline, movieObject.tagline) && Objects.equals(title, movieObject.title) && video == movieObject.video && voteAverage == movieObject.voteAverage && voteCount == movieObject.voteCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(adult, budget, genres, homepage, id, imdb_id, originalLanguage, originalTitle, overview, popularity, posterPath, productionCompanies, productionCountries, releaseDate, revenue, runtime, spokenLanguages, status, tagline, title, video, voteAverage, voteCount);
    }

    @Override
    public String toString() {
        return "{" +
            " adult='" + isAdult() + "'" +
            ", budget='" + getBudget() + "'" +
            ", genres='" + getGenres() + "'" +
            ", homepage='" + getHomepage() + "'" +
            ", id='" + getId() + "'" +
            ", imdb_id='" + getImdb_id() + "'" +
            ", originalLanguage='" + getOriginalLanguage() + "'" +
            ", originalTitle='" + getOriginalTitle() + "'" +
            ", overview='" + getOverview() + "'" +
            ", popularity='" + getPopularity() + "'" +
            ", posterPath='" + getPosterPath() + "'" +
            ", productionCompanies='" + getProductionCompanies() + "'" +
            ", productionCountries='" + getProductionCountries() + "'" +
            ", releaseDate='" + getReleaseDate() + "'" +
            ", revenue='" + getRevenue() + "'" +
            ", runtime='" + getRuntime() + "'" +
            ", spokenLanguages='" + getSpokenLanguages() + "'" +
            ", status='" + getStatus() + "'" +
            ", tagline='" + getTagline() + "'" +
            ", title='" + getTitle() + "'" +
            ", video='" + isVideo() + "'" +
            ", voteAverage='" + getVoteAverage() + "'" +
            ", voteCount='" + getVoteCount() + "'" +
            "}";
    }

   

   

}



