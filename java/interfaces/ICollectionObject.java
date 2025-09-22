package interfaces;
import java.lang.Comparable;
import java.util.Calendar;
import stores.*;


public interface ICollectionObject{
    



    public int getFilmID();

    public void setFilmID(int filmID);

    public int getCollectionID();

    public void setCollectionID(int collectionID);

    public String getCollectionName() ;

    public void setCollectionName(String collectionName);

    public String getCollectionPosterPath();

    public void setCollectionPosterPath(String collectionPosterPath);

    public String getCollectionBackdropPath();

    public void setCollectionBackdropPath(String collectionBackdropPath);


    @Override
    public String toString();
}
