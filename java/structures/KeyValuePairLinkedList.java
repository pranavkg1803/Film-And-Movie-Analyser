package structures;

public class KeyValuePairLinkedList<K extends Comparable<K>,V> {

    protected ListElement<KeyValuePair<K,V>> head;
    protected int size;
    
    public KeyValuePairLinkedList() {
        head = null;
        size = 0;
    }
    
    public void add(K key, V value) {
        this.add(new KeyValuePair<K,V>(key,value));
    }

    public void add(KeyValuePair<K,V> kvp) {
        ListElement<KeyValuePair<K,V>> new_element = 
                new ListElement<>(kvp);
        new_element.setNext(head);
        head = new_element;
        size++;
    }
    
    public int size() {
        return size;
    }
    
    public ListElement<KeyValuePair<K,V>> getHead() {
        return head;
    }
    
    public KeyValuePair<K,V> get(K key) {
        ListElement<KeyValuePair<K,V>> temp = head;
        
        while(temp != null) {
            if(temp.getValue().getKey().equals(key)) {
                return temp.getValue();
            }
            
            temp = temp.getNext();
        }
        
        KeyValuePair<K,V> nullKVP = new KeyValuePair<K,V>(null, null); 
        return nullKVP;
    }

    public KeyValuePair<K,V> get(K key, V value) {
        ListElement<KeyValuePair<K,V>> temp = head;
        
        while(temp != null) {
            if(temp.getValue().getKey().equals(key) && temp.getValue().getValue().equals(value)) { //when you do .equal on value you are doihng .equals on the object which sees all parts of it so can differenciate
                return temp.getValue();
            }
            
            temp = temp.getNext();
        }
        
        KeyValuePair<K,V> nullKVP = new KeyValuePair<K,V>(null, null); 
        return nullKVP;
    }


    public Boolean remove (K key){
        ListElement<KeyValuePair<K,V>> ptr = head;
        while(ptr!= null){
            if(ptr.getValue().getKey().equals(key)) {
                ptr.remove();
                return true;
            }
            
            ptr = ptr.getNext();
        }

        return false;
        }

    }



