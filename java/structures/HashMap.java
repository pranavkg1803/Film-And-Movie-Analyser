package structures;
import structures.*;
// IMPORTANT, HASHMAP IS AN ARRAY OF KEYVALUEPAIRLINKEDLIST, NOT LIKEDLIST WE HAVE
//import ArrayList.java;
// This line allows us to cast our object to type (E) without any warnings.
// For further detais, please see: http://docs.oracle.com/javase/1.5.0/docs/api/java/lang/SuppressWarnings.html
@SuppressWarnings("unchecked") 
public class HashMap<K extends Comparable<K>,V> implements IMap<K,V> {

    protected KeyValuePairLinkedList<K,V>[] table;
    
    public HashMap() {
        /* for very simple hashing, primes reduce collisions */
        this(15110);
    }
    
    public HashMap(int size) {
        table = new KeyValuePairLinkedList[size];
        initTable();
    }

    public int find(K key) {
        //returns the number of comparisons required to find element using Linear Search.
        int hash_code = hash(key);
        int location = hash_code % table.length;
        int comparisons = 0;
        ListElement<KeyValuePair<K,V>> ptr = table[location].head;
        while ((ptr.getValue().getKey().equals(key)) != true) {
            
            if ((ptr.getValue().getKey().equals(key)) != true){
                ptr = ptr.getNext();
                comparisons++;
                System.out.println("No match");
                System.out.println(comparisons);

            } 
        }
        if ((ptr.getValue().getKey().equals(key)) == true) {
            comparisons++;
            System.out.println("Yes match");
            System.out.println(comparisons);
        }
        
        return comparisons;
    }
    //The average number of comparisons will be the size of the has 
    // O(n/size of hashmap) which if the size is constant will be O(n) at
    // a worst case. However at an average case n/size is a more accurate answer

    
    protected void initTable() {
        for(int i = 0; i < table.length; i++) {
            table[i] = new KeyValuePairLinkedList<>();   //at each entry in the hashmap array table we have a keyvaluepairlinkedList
        }
    }
    
    protected int hash(K key) {
        int code = key.hashCode();
        return code;    
    }
    

    public void add(K key, V value) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        
        System.out.println("Adding " + value + " under key " + key + " at location " + location);
        
        table[location].add(key,value);
    }

    public void set(K key, V value) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
    
        ListElement<KeyValuePair<K,V>> ptr = table[location].head;
    
        while (ptr != null) {
            if (ptr.getValue().getKey().equals(key)) {
                ptr.getValue().setValue(value); // we get the keyvalue pair from the list element and then set the value of it.
                return;
            }
            ptr = ptr.getNext();
        }
    
        // Key not found in list, so add new key-value pair
        table[location].add(key,value);
    }

    public V get(K key) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        
        KeyValuePairLinkedList<K,V> list = table[location];

        KeyValuePair<K,V> KVP = list.get(key);
        return KVP.getValue();
    }

    public V get(K key, V value) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        
        KeyValuePairLinkedList<K,V> list = table[location];

        KeyValuePair<K,V> KVP = list.get(key, value);
        return KVP.getValue();
    }



    /**
    getALl() will get all the values that share the same key as they will land
    on the same entry in the hash table. However due to collision not all on
    the hash table will be of the key, so we need to filter for the ones that
    do share the same key.
    */
    public PArrayList<V> getAll(K key) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
    
        PArrayList<V> values = new PArrayList<>();
        ListElement<KeyValuePair<K,V>> ptr = table[location].head;

        
    
        while (ptr != null) { //making sure key is the same and also so is the object
            if (ptr.getValue().getKey().equals(key))         //should check if current value in linked list = values of given key's value
            // is is getValue twice as one is for the listElement and one is for the KeyValuePair which is the value in the listElement                (ptr.getValue().getValue().equals(table[location].get(key).getValue())
                {              //edited
                  V itemToAdd = ptr.getValue().getValue();
                  values.add(itemToAdd);
                }
            ptr = ptr.getNext();
        }
    
        return values;
    }

    


    public Boolean remove(K key, V value) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        ListElement<KeyValuePair<K,V>> ptr = table[location].head;
        boolean removed = false;
        while (ptr != null) {
            if (ptr.getValue().getKey().equals(key) && ptr.getValue().getValue().equals(value)) {
                ptr.getValue().setValue(null);
                ptr.getValue().setKey(null);
                removed = true;
            }
         
        }
        return removed; //return removed if no KVP is found. Then remove will be False.
    }


    public Boolean remove(K key) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        KeyValuePairLinkedList<K,V> list = table[location];
    
        return list.remove(key);
    }

    public PArrayList<V> getAllValues() {
        PArrayList<V> values = new PArrayList<>();
        for(int i = 0; i < table.length; i++) { //remember table is an array
            KeyValuePairLinkedList<K,V> list = table[i];
            ListElement<KeyValuePair<K,V>> ptr = list.head;
            while(ptr != null) {
                values.add(ptr.getValue().getValue());
                ptr = ptr.getNext();
            }
        }
        return values;
    }

    public boolean containsKey(K key) {
        int hash_code = hash(key);
        int location = hash_code % table.length;
    
        ListElement<KeyValuePair<K, V>> ptr = table[location].head;
        while (ptr != null) {
            if (ptr.getValue().getKey().equals(key)) {
                return true;
            }
            ptr = ptr.getNext();
        }
    
        return false;
    }
    
}

