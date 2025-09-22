package interfaces;

import stores.Cast;
import stores.Crew;
import stores.Ratings;
import stores.*;

public interface ICreditsObject {


    public int getId();

    public void setId(int id);

    public Cast[] getCast();

    public void setCast(Cast[] cast);

    public Crew[] getCrew();

    public void setCrew(Crew[] crew);

    public CreditsObject id(int id);

    public CreditsObject cast(Cast[] cast);

    public CreditsObject crew(Crew[] crew);

    @Override
    public boolean equals(Object o);

    @Override
    public int hashCode();

    @Override
    public String toString();

}