package structures;
import structures.*;
import java.util.Arrays;

/**
* A generic implementation of the IList iterface.
*/
public class PArrayList<E> implements IList<E> {

    private Object[] array;
    private int size;
    private int capacity;

    public int theCapacity(){
        return this.capacity;
    }

    
    public PArrayList() {
        this.capacity = 1000;
        this.array = new Object[capacity];
        this.size = 0;
    }
    
    public boolean add(E element) {
        if (size == this.array.length) {
            resize(size*2);
        }
        this.array[size++] = element;
        return true;
    }

    public boolean contains(E element) {
        return this.indexOf(element) >= 0;
    }

    public void clear() {
        this.capacity = 100;
        this.array = new Object[capacity];
        this.size = 0;
    }
    
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    public int size() {
        return size;
    }
    
    // This line allows us to cast our object to type (E) without any warnings.
    // For further detais, please see: http://docs.oracle.com/javase/1.5.0/docs/api/java/lang/SuppressWarnings.html
    @SuppressWarnings("unchecked") 
    public E get(int index) {
        return (E) this.array[index]; //we type cast to make sure only E is returned
    }
    
    public int indexOf(E element) {
        for (int i=0;i<this.size();i++) {
            if (element.equals(this.get(i))) {
                return i;
            }
        }
        return -1;
    }

    public boolean remove(E element) { //shifts every element after the index of our element, back by one.
        int index = this.indexOf(element);
        if (index >= 0) {
            E removed = this.get(index);
            for (int i=index+1;i<this.size();i++) {
                this.set(i-1, this.get(i));
            }
            this.array[size-1] = null;
            size--;
            return true;
        }
        return false;
    }

    public E removeIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        E removed = this.get(index);
        for (int i = index + 1; i < size; i++) {
            this.set(i - 1, this.get(i));
        }
        this.array[size - 1] = null;
        size--;
        return removed;
    }

   // public boolean replaceSpecific(E element) {
        
    //}



    public E set(int index, E element) {
        if (index >= this.size()) {
            throw new ArrayIndexOutOfBoundsException("index > size: "+index+" >= "+size);
        }
        E replaced = this.get(index);
        if (replaced == null){
            this.add(element);
            return replaced;
        }
        this.array[index] = element;
        return replaced;
    }

    

    @SuppressWarnings("unchecked") // to suppress the unchecked cast warning
    public E[] toArray() {
        E[] result = (E[]) new Object[this.size];
        System.arraycopy(this.array, 0, result, 0, this.size);
        return result;
    }



    
    
    public String toString() {
        if (this.isEmpty()) {
            return "[]";
        }
        StringBuilder ret = new StringBuilder("[");
        for (int i=0;i<size;i++) {
            ret.append(this.get(i)).append(", ");
        }
        ret.deleteCharAt(ret.length()-1);
        ret.setCharAt(ret.length()-1, ']');
        return ret.toString();
    }
    
    public void resize(int newsize) {
        this.array = Arrays.copyOf(this.array, newsize + 10);
    }

    public PArrayList<E> intersection(PArrayList<E> otherList) {
        PArrayList<E> result = new PArrayList<E>();
    
        for (int i = 0; i < this.size(); i++) {
            E element = this.get(i);
            if (otherList.contains(element)) {
                result.add(element);
            }
        }
    
        return result;
    }

    public void reverse() {
        for (int i = 0; i < size / 2; i++) {
            E temp = get(i);
            set(i, get(size - 1 - i));
            set(size - 1 - i, temp);
        }
    }
    
}
