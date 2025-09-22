package stores;
import java.util.Calendar;
import java.util.Objects;
import stores.*;

import interfaces.ICollectionObject;

public class CollectionObject implements interfaces.ICollectionObject {

    private int filmID = -1;
    private int collectionID = -1;
    private String collectionName = "";
    private String collectionPosterPath = "";
    private String collectionBackdropPath = "";

    public CollectionObject() {
    }



    public CollectionObject(int filmID, int collectionID, String collectionName, String collectionPosterPath, String collectionBackdropPath) {
        this.filmID = filmID;
        this.collectionID = collectionID;
        this.collectionName = collectionName;
        this.collectionPosterPath = collectionPosterPath;
        this.collectionBackdropPath = collectionBackdropPath;
    }



    public int getFilmID() {
        return this.filmID;
    }

    public void setFilmID(int filmID) {
        this.filmID = filmID;
    }

    public int getCollectionID() {
        return this.collectionID;
    }

    public void setCollectionID(int collectionID) {
        this.collectionID = collectionID;
    }

    public String getCollectionName() {
        return this.collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public String getCollectionPosterPath() {
        return this.collectionPosterPath;
    }

    public void setCollectionPosterPath(String collectionPosterPath) {
        this.collectionPosterPath = collectionPosterPath;
    }

    public String getCollectionBackdropPath() {
        return this.collectionBackdropPath;
    }

    public void setCollectionBackdropPath(String collectionBackdropPath) {
        this.collectionBackdropPath = collectionBackdropPath;
    }


    @Override
    public String toString() {
        return "{" +
            " filmID='" + getFilmID() + "'" +
            ", collectionID='" + getCollectionID() + "'" +
            ", collectionName='" + getCollectionName() + "'" +
            ", collectionPosterPath='" + getCollectionPosterPath() + "'" +
            ", collectionBackdropPath='" + getCollectionBackdropPath() + "'" +
            "}";
    }


}
