package structures;
import structures.*;
import java.util.Arrays;

public class Queue<T> {
    
    private T[] arr;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        this.arr = (T[]) new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
        this.capacity = capacity;
    }
    
    /**
    * Returns true if no elements are in the list. This is useful for determining whether a list is empty
    */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
    * Returns true if the queue is full. This is used to determine if we can add more elements to the
    */
    public boolean isFull() {
        return size == capacity;
    }
    
    /**
    * Returns the number of elements in this list.
    */
    public int size() {
        return size;
    }
    
    /**
    * Adds an item to the queue. Throws RuntimeException if queue is full. This is a thread - safe method
    * 
    * @param item - the item to be
    */
    public void enqueue(T item) {
        // throw an exception if queue is full.
        if (isFull()) {
            throw new RuntimeException("Queue is full");
        }
        rear = (rear + 1) % capacity;
        arr[rear] = item;
        size++;
    }
    
    /**
    * Removes and returns the item at the front of the queue. This is equivalent to pop () except that it does not remove the item from the queue.
    * 
    * 
    * @return the item at the front of the queue or null if the queue is empty ( has no items to dequeue
    */
    public T dequeue() {
        // throw an exception if queue is empty.
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        T item = arr[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }
    
    /**
    * Returns the element at the front of the queue without removing it. This is equivalent to pop ( arr [ front ] )
    * 
    * 
    * @return the element at the front of the
    */
    public T peek() {
        // throw an exception if queue is empty.
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return arr[front];
    }
    
    /**
    * Removes all elements from this deque. The deque will be empty after this call returns ( even if it is empty )
    */
    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }
    
    /**
    * Returns true if the queue contains the item. This is O ( n ) where n is the size of the queue
    * 
    * @param item - the item to search
    */
    public boolean contains(T item) {
        // Returns true if the item is in the array.
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            // Check if the item is in the array
            if (arr[index].equals(item)) {
                return true;
            }
        }
        return false;
    }

    /**
    * Retrieves and removes the head of this queue. This method does not remove the head of the queue.
    * 
    * 
    * @return the head of this queue or null if this queue is empty ( has no elements ) or if there are no
    */
    public T poll() {
        // Returns null if the list is empty.
        if (isEmpty()) {
            return null;
        }
        T item = arr[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }
    
    
    
}