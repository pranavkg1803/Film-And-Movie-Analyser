package stores;
import java.util.Calendar;
import java.util.Objects;
import stores.*;

import interfaces.ICredits;
import java.util.Comparator;

public class CastWrapper implements interfaces.ICastWrapper {

    private int id = -1;
    private Cast cast = null;

    public CastWrapper() {
    }

    public CastWrapper(int id, Cast cast) {
        this.id = id; //this is movieID
        this.cast = cast;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cast getCast() {
        return this.cast;
    }

    public void setCast(Cast cast) {
        this.cast = cast;
    }

    public CastWrapper id(int id) {
        setId(id);
        return this;
    }

    public CastWrapper cast(Cast cast) {
        setCast(cast);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof CastWrapper)) {
            return false;
        }
        CastWrapper castWrapper = (CastWrapper) o;
        return id == castWrapper.id && Objects.equals(cast, castWrapper.cast);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cast);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", cast='" + getCast() + "'" +
            "}";
    }
}
