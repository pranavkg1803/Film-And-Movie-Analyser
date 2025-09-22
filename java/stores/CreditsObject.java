package stores;
import java.util.Calendar;
import java.util.Objects;
import stores.*;

import interfaces.ICredits;
import java.util.Comparator;
//in the creditsObject we are still storing an array of crew and not an array of crewWrappers
public class CreditsObject implements interfaces.ICreditsObject {

    private int id = -1; //movieID
    private Cast[] cast = null;
    private Crew[] crew = null;




    public CreditsObject() {
    }

    public CreditsObject(int id, Cast[] cast, Crew[] crew) {
        this.id = id; // the movie ID
        this.cast = cast;
        this.crew = crew;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cast[] getCast() {
        return this.cast;
    }

    public void setCast(Cast[] cast) {
        this.cast = cast;
    }

    public Crew[] getCrew() {
        return this.crew;
    }

    public void setCrew(Crew[] crew) {
        this.crew = crew;
    }

    public CreditsObject id(int id) {
        setId(id);
        return this;
    }

    public CreditsObject cast(Cast[] cast) {
        setCast(cast);
        return this;
    }

    public CreditsObject crew(Crew[] crew) {
        setCrew(crew);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof CreditsObject)) {
            return false;
        }
        CreditsObject creditsObject = (CreditsObject) o;
        return id == creditsObject.id && Objects.equals(cast, creditsObject.cast) && Objects.equals(crew, creditsObject.crew);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cast, crew);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", cast='" + getCast() + "'" +
            ", crew='" + getCrew() + "'" +
            "}";
    }









}