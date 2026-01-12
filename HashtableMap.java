import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.List;

public class HashtableMap<KeyType, ValueType> implements MapADT<KeyType, ValueType> {

    //pair will store the key and values in the hashtable array
    protected class Pair {
        public KeyType key;
        public ValueType value;

        public Pair(KeyType key, ValueType value) {
            this.key = key;
            this.value = value;
        }
    }

    private int numKeys = 0; //tracks number of keys

    //table will store key and value pairs as a linked list
    protected LinkedList<Pair>[] table = null;

    //CUSTOM CONSTRUCTOR
    @SuppressWarnings("unchecked")
    public HashtableMap(int capacity) {
        table = (LinkedList<Pair>[]) new LinkedList[capacity]; //assigns table to a new array of linked lists, then casted into an array of Linked lists of pairs
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<Pair>();
        }
    }

    //DEFAULT CONSTRUCTOR: CAPACITY == 64
    @SuppressWarnings("unchecked")
    public HashtableMap() {
        table = (LinkedList<Pair>[]) new LinkedList[64]; //assigns table to a new array of linked lists, then casted to LinkedList<Pair>
        for (int i = 0; i < table.length; i++) {
            table[i] = new LinkedList<Pair>();
        }
    }

    //IMPLEMENTED METHODS FROM MapADT

    /**
     * Adds a new key,value pair/mapping to this collection.It is ok that the value is null.
     * @param key the key of the key,value pair
     * @param value the value that key maps to
     * @throws IllegalArgumentException if key already maps to a value
     * @throws NullPointerException if key is null
     */
    public void put(KeyType key, ValueType value) throws IllegalArgumentException {
        //if key is null
        if (key == null) {
            throw new NullPointerException("Key cannot be null");
        }
        //if key is already contained in hash
        if (this.containsKey(key)) {
            throw new IllegalArgumentException("Key already mapped to value");
        }
        //passed all checks, proceed to insert
        Pair inputTuple = new Pair(key, value);
        int index = abs(key.hashCode()) % table.length; //try Objects.hash(key) if doesn't work
        table[index].add(inputTuple); //table[index] yields a linked list, insert the input in

        numKeys++; //increment numKeys to keep track of size of hash

        ////////////////////////////////////////////////////////////////////////////////////////
        /////////////////REHASHING//////////////////////////////////////////////////////////////

        //Specification: Dynamically grow your hashtable by doubling its capacity and rehashing, 
        //whenever its load factor becomes greater than or equal to 80%.
        //You can define private helper methods to better organize the code that does this.

        //if the load factor becomes too high, double size of hash
        if ((double) numKeys / table.length >= 0.8) {
            //store a reference to table 
            LinkedList<Pair>[] temp = table; //will be deleted after
            //double size of existing array
            table = (LinkedList<Pair>[]) new LinkedList[temp.length * 2];
            for (int i = 0; i < table.length; i++) {
                table[i] = new LinkedList<Pair>();
            }

            //go through everything and rehash
            for (int i = 0; i < temp.length; i++) {
                for (Pair p : temp[i]) {
                    int newIndex = abs(p.key.hashCode()) % table.length;
                    table[newIndex].add(p);
                }
            }
        }
    }

    /**
     * Checks whether a key maps to a value in this collection.
     * @param key the key to check
     * @return true if the key maps to a value, and false is the
     *         key doesn't map to a value
     */
    @Override
    public boolean containsKey(KeyType key) {
        //first get the expected index of the hash
        int index = abs(key.hashCode()) % table.length;
        for (Pair p : table[index]) {
            if (p.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the specific value that a key maps to.
     * @param key the key to look up
     * @return the value that key maps to
     * @throws NoSuchElementException when key is not stored in this
     *         collection
     */
    @Override
    public ValueType get(KeyType key) throws NoSuchElementException {
        //if the key is not contained, throw exception
        if (!this.containsKey(key)) {
            throw new NoSuchElementException("does not contain specified key");
        }

        int index = abs(key.hashCode()) % table.length;

        //go through the entire linked list in the specified index to find value
        for (int i = 0; i < table[index].size(); i++) {
            //found match
            if (table[index].get(i).key.equals(key)) {
                return table[index].get(i).value;
            }
        }
        //means containsKey not working
        throw new NoSuchElementException("fatal1");
    }

    /**
     * Remove the mapping for a key from this collection.
     * @param key the key whose mapping to remove
     * @return the value that the removed key mapped to
     * @throws NoSuchElementException when key is not stored in this
     *         collection
     */
    @Override
    public ValueType remove(KeyType key) throws NoSuchElementException {
        //check if the key exists in the first place
        if (!this.containsKey(key)) {
            throw new NoSuchElementException("does not contain specified key");
        }

        ValueType toReturn = null;
        int index = abs(key.hashCode()) % table.length;

        //go through the entire linked list in the specified index to find value
        for (int i = 0; i < table[index].size(); i++) {
            //found match
            if (table[index].get(i).key.equals(key)) {
                toReturn = table[index].get(i).value;
                table[index].remove(i);
                numKeys--;
                return toReturn;
            }
        }
        //should never reach here
        throw new NoSuchElementException("fatal2");
    }

    /**
     * Removes all key,value pairs from this collection.
     */
    @Override
    public void clear() {
        //just traverse through the entire table and clear every linked list
        //do NOT set reference in each table null as we still want to keep empty linked list in there to receive new
        //elements when ready
        for (int i = 0; i < table.length; i++) {
            //clear every linked list
            table[i].clear();
        }
        numKeys = 0;
    }

    /**
     * Retrieves the number of keys stored in this collection.
     * @return the number of keys stored in this collection
     */
    @Override
    public int getSize() {
        //number of keys stored
        return numKeys;
    }

    /**
     * Retrieves this collection's capacity.
     * @return the size of the underlying array for this collection
     */
    @Override
    public int getCapacity() {
        //capacity is just the size of the table
        return table.length;
    }

    /**
     * This method should return a new LinkedList containing all key pairs in the table.
     */
    public List<KeyType> getKeys(){
        LinkedList<KeyType> toReturn = new LinkedList<>();
        for (int i = 0; i < table.length; i++){
            for (int j = 0; j < table[i].size(); j++){
                toReturn.add(table[i].get(j).key);
            }
        }
        return toReturn;
    }

    //DEVELOPING TESTS
    /**
     * Due to import restrictions, I implemented an absolute value helper method
     */
    private static int abs(int input) {
        if (input >= 0) {
            return input;
        } else {
            return -1 * input;
        }
    }
}
