package interfaces;
import java.lang.Comparable;
import stores.*;

public interface ICastWrapper {

    public int getId();

    public void setId(int id);

    public Cast getCast();

    public void setCast(Cast cast);

    public CastWrapper id(int id);

    public CastWrapper cast(Cast cast);

    @Override
    public boolean equals(Object o);

    @Override
    public int hashCode();

    @Override
    public String toString();
    


}
