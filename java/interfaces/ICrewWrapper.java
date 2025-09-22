package interfaces;
import java.lang.Comparable;
import stores.*;

public interface ICrewWrapper{

    public int getId();

    public void setId(int id);

    public Crew getCrew();

    public void setCrew(Crew crew);

    public CrewWrapper id(int id);

    public CrewWrapper crew(Crew crew);

    @Override
    public boolean equals(Object o);

    @Override
    public int hashCode();

    @Override
    public String toString();
}