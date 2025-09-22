package stores;
import java.util.Calendar;
import java.util.Objects;
import stores.*;

import interfaces.ICredits;
import java.util.Comparator;

public class CrewWrapper implements interfaces.ICrewWrapper {

    private int id = -1;
    private Crew crew = null;

    public CrewWrapper() {
    }

    public CrewWrapper(int id, Crew crew) {
        this.id = id;
        this.crew = crew;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Crew getCrew() {
        return this.crew;
    }

    public void setCrew(Crew crew) {
        this.crew = crew;
    }

    public CrewWrapper id(int id) {
        setId(id);
        return this;
    }

    public CrewWrapper crew(Crew crew) {
        setCrew(crew);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof CrewWrapper)) {
            return false;
        }
        CrewWrapper crewWrapper = (CrewWrapper) o;
        return id == crewWrapper.id && Objects.equals(crew, crewWrapper.crew);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, crew);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", crew='" + getCrew() + "'" +
            "}";
    }


    

}