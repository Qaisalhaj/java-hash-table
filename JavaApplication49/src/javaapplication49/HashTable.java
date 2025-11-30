package javaapplication49;

public class HashTable {

    private static int INITIAL_SIZE = 16; //Number of buckets
    private HashEntry[] entries; //Data (made of array of linked lists)

    public HashTable() {
        entries = new HashEntry[INITIAL_SIZE]; // Array size = number of buckets
    }

    //Insert data into hash-table
    public void put(String key, String value) {
        
        int hash = getHash(key); //Key to index
        
        HashEntry hashEntry = new HashEntry(key, value);
        if (entries[hash] == null) {
            entries[hash] = hashEntry;
        } // If there is already an entry at current hash
        // position, add entry to the linked list.
        else {
            HashEntry temp = entries[hash];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = hashEntry;
        }
    }

    /**
     * Returns 'null' if the element is not found.
     */
    public String get(String key) {
        int hash = getHash(key);
        if (entries[hash] != null) {
            HashEntry temp = entries[hash];

            // Check the entry linked list for march
            // for the given 'key'
            while (!temp.key.equals(key)
                    && temp.next != null) {
                temp = temp.next;
            }
            return temp.value;
        }

        return null;
    }

    //Returns the index (bucket id) in the array
    private int getHash(String key) {
        // piggy backing on java string
        // hashcode implementation.
        return key.hashCode() % INITIAL_SIZE;
    }

    @Override
    public String toString() {
        int bucket = 0;
        StringBuilder hashTableStr = new StringBuilder();
        for (HashEntry entry : entries) {
            if (entry == null) {
                continue;
            }
            hashTableStr.append("\n bucket[")
                    .append(bucket)
                    .append("] = ")
                    .append(entry.toString());
            bucket++;
            HashEntry temp = entry.next;
            while (temp != null) {
                hashTableStr.append(" -> ");
                hashTableStr.append(temp.toString());
                temp = temp.next;
            }
        }
        return hashTableStr.toString();
    }
    
}

