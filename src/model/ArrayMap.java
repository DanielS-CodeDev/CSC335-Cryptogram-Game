/**
 * A Data Structure that is Generic that holds Key Value pairs that extends
 * the AbstractMap class. Uses two Object arrays for holding the key's and
 * values. 
 * 
 * @author Daniel Shapiro
 * @version 1.0
 */

package model;
import java.util.AbstractMap;
import java.util.Set;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class ArrayMap<K, V> extends AbstractMap<K, V> {
	
	/**
	 * The length of the 'keyArr' and 'valArr' arrays.
	 */
	int sizeOfArr;
	
	/**
	 * Object array that holds the keys to the hash map.
	 */
	Object[] keyArr;
	
	/**
	 * Object array that holds the values to the hash map.
	 */
	Object[] valArr;
	
	/**
	 * Count of the number of mappings in the array.
	 */
	int numOfMapping;
	
	/**
	 * Constructor of the AbstractMap class.
	 * 
	 * <p>Defines the fields of the class. Creates the key and value object
	 * arrays with the default size of 10 to start out with and the number of
	 * current mappings to 0.
	 * 
	 */
	public ArrayMap() {
		
		this.sizeOfArr = 10; // default size of the array
		this.keyArr = new Object[sizeOfArr];
		this.valArr = new Object[sizeOfArr];
		this.numOfMapping = 0;
		
	}
	
	/**
	 * Puts the key value pair into ArrayMap.
	 * 
	 * <p>If they key does not exist yet it puts the key value pair in the
	 * earliest possible spot using {@link #addKeyValue(K key, V value)}. If the
	 * key does exist then it updates the value using
	 * {@link #updateValue(V value, int index)}. Function determines if a key
	 * exists or not through {@link #getIndexOfKey(K key)}. Method calls
	 * {@link #doubleSpace()} when the ArrayMap is full to increase the size
	 * before new mappings are added.</p>
	 * 
	 * @param key Generic K, key for a key, value pair in the ArrayMap
	 * @param value Generic V, value for a key, value pair in the ArrayMap
	 * @return Type Generic V. Returns the old value before updating the key
	 * value pair. If the pair is new it returns null.
	 */
	@Override
	public V put(K key, V value) { 
		
		// Check if the key exists
		int keyIndex = this.getIndexOfKey(key);	
		
		// Update Value in Hash Map, -1 means key does not exist
		if (keyIndex != -1) {
		
			// Update the value within the Hash Map, get old value
			V oldValue = this.updateValue(value, keyIndex);
			return oldValue; // Return the old value
		}
		
		// If next available spot is equal to size we need to update the size
		if (numOfMapping == sizeOfArr) {
			this.doubleSpace();
		}
		
		// Put Key value pair into Hash Map
		this.addKeyValue(key, value);
		return null; // Return old value which is null
	}
	
	
	/**
	 * Returns index of a key value from the field of keyArr.
	 * 
	 * <p>Method makes the assumption that every key within the Hash Map is
	 * unique.</p>
	 * 
	 * @param key Generic type for the Key of ArrayMap.
	 * @return An integer of the index where key is within the field keyArr. If
	 * the key is not in the array -1 is returned.
	 */
	private int getIndexOfKey(K key) {
		
		// Loop through to see if key in the keyArr
		for (int i = 0; i < this.sizeOfArr; ++i) {
			
			Object currKey = this.keyArr[i]; // Get the key
			
			// Return the index of the key in the array
			if ((currKey != null) && (currKey.equals(key))) {
				return i; 
			}
		}
		return -1; // Key does not exist
	}
	
	/**
	 * Updates the value within the Hash Map based on the index.
	 * 
	 * @param value Generic V, the new value for the Hash Map
	 * @param index A integer index for were the new value will be 
	 * @return The Generic V which is the old value that is replaced.
	 */
	@SuppressWarnings("unchecked") // Know that output type is correct to cast
	private V updateValue(V value, int index) {
		Object oldValue = this.valArr[index]; // Get the old value
		this.valArr[index] = value; // Update the value at the index
		
		return (V) oldValue; 
	}
	
	/**
	 * Adds in the key value pair to ArrayMap.
	 * 
	 * <p>The next available spot is denoted by the 'numOfMapping' field. For
	 * example if there are 0 mappings the next available index is 0. Once the
	 * new key, value pair is added 'numOfMapping' is incremented. Method
	 * assumes that the key is unique to the ArrayMap.</p>
	 * 
	 * @param key Generic K, the new key for the Hash Map
	 * @param value Generic V, the new value for the Hash Map
	 */
	private void addKeyValue(K key, V value) {
		
		// Put in key value at next available spot 
		this.keyArr[numOfMapping] = key;
		this.valArr[numOfMapping] = value;
		
		numOfMapping += 1; // Added a new mapping
	}
	
	/**
	 * Doubles the size of both the key and value arrays.
	 * 
	 */
	private void doubleSpace() {
		
		int newSize = this.sizeOfArr*2; // Double the size
		
		// Create the double sized arrays
		Object[] newKeyArr = new Object[newSize];
		Object[] newValArr = new Object[newSize];
		
		// Loop over using old length and copy over the references
		for (int i = 0; i < this.sizeOfArr; ++i) {
			newKeyArr[i] = this.keyArr[i];
			newValArr[i] = this.valArr[i];
		}
		
		// Update the fields
		this.keyArr = newKeyArr;
		this.valArr = newValArr;
		this.sizeOfArr = newSize;
	}
	
	/**
	 * Getter for the number of mappings of the hash map.
	 * 
	 * @return A integer of the number of current mappings in the ArrayMap.
	 */
	@Override
	public int size() {
		return this.numOfMapping;
	}
	
	/**
	 * Retrieves a ArrayMapEntrySet Object.
	 * 
	 * @return A {@code Set<Entry<K, V>>} type object, ArrayMapEntrySet. 
	 */
	@Override
	public Set<Entry<K, V>> entrySet() {
		return new ArrayMapEntrySet();
	}
	
	
	
	/**
	 * Private inner class of ArrayMap that represents the key, value pairs for
	 * the ArrayMap.
	 */
	private class ArrayMapEntrySet extends AbstractSet<Entry<K,V>> {
				
		/**
		 * Returns the size of ArrayMapEntrySet.
		 * 
		 * <p>Since ArrayMapEntrySet does not physically hold a set of pairs it
		 * uses the data from ArrayMap utilizing the {@link ArrayMap#size()}
		 * method. The size for ArrayMap is the number of mappings which is
		 * the same as the number of pairs within a set.</p>
		 * 
		 * @return A integer of the number of current mappings in the ArrayMap.
		 */
		@Override
		public int size() {
			
			// Reach out to the outer ArrayMap instance and use size
			return ArrayMap.this.size();
		}
		
		/**
		 * Determines if an Entry object equals one within the set.
		 * 
		 * <p>Suppressed unchecked exception since at runtime I can not check
		 * types due to type erasure. Also later in the method it checks if
		 * the key and value are in the arrays so even if wrong types are passed
		 * in the program will not crash. Method  checks if the Object is an
		 * instance of Map.Entry, the key is within the keyArr field in
		 * ArrayMap, and if the value's match.</p>
		 * 
		 * @param o An Object that is determined to hold a key/value pair
		 * @return A boolean, true if the key value pair exists within the set
		 * and false if it does not.
		 */
		@Override
		@SuppressWarnings("unchecked") 
		public boolean contains(Object o) {
			
			// Check if the object is not an instance of Entry.
			if (!(o instanceof Map.Entry)) {
				return false; 
			}
			
			// Get key and its index within the key array
			K key = ((Map.Entry<K,V>)o).getKey();
			int keyIndex = ArrayMap.this.getIndexOfKey(key);
			
			if (keyIndex == -1) {
				return false; // index -1 means its not in the key array
			}
			
			// Get the value and check if its in the value array
			V value = ((Map.Entry<K,V>)o).getValue();
			V valueInArr = (V) ArrayMap.this.valArr[keyIndex];
			
			if (!value.equals(valueInArr)) {
				return false; // Value in not at same key index in value array
			}
			
			return true; // Passed all checks above so the pair is in ArrayMap
		}
		
		/**
		 * Retrieves an iterator that walks over the Set of key value pairs
		 * within ArrayMap.
		 * 
		 * @return A type {@code Iterator<Entry<K,V>>} and the object that is
		 * returned is a ArrayMapEntrySetIterator.
		 */
		@Override
		public Iterator<Entry<K,V>> iterator() {
			return new ArrayMapEntrySetIterator<Entry<K,V>>();
		}
	} 
	
	
	
	/**
	 * Private inner class of ArrayMap that represents the iterator that walks
	 * over the set of key value pairs.
	 */
	private class ArrayMapEntrySetIterator<T> implements Iterator<T> {
		
		/**
		 * Holds the current iterator index 
		 */
		private int currIndex;
		
		/**
		 * Boolean flag for the next method. 
		 * 
		 * <p>True if the next method has been called, allowing the remove 
		 * method to be used. False if the next method has not been called not
		 * allowing the remove method to be called.</p> 
		 */
		private boolean isNextCalled;
		
		/**
		 * Constructor of the private inner class that defines the current
		 * iterator index field and a field to determine if the next method
		 * has been called or not.
		 */
		public ArrayMapEntrySetIterator() {
			this.currIndex = 0;
			this.isNextCalled = false; // at start Next Is not called
		}
		
		/**
		 * Determines if we can continue to iterate some more.
		 * 
		 * @return A boolean, true if the current place in the iteration is
		 * less than the number of pairs. False if there are no more pairs to
		 * iterate through.
		 */
		@Override
		public boolean hasNext() {
			
			if (this.currIndex < ArrayMap.this.numOfMapping) {
				return true; // If we can iterate some more
			}
			return false; // can't iterate more, at the end
		}
		
		/**
		 * Retrieves the next key value pair.
		 * 
		 * <p>Suppresses the unchecked warning since with Java generic's the 
		 * method can not check T at runtime to make sure it is the proper type.
		 * When ArrayMapEntryIterator is instantiated T must be a parent class
		 * to SimpleEntry. Method assumes that there is something next to
		 * retrieve.</p>
		 * 
		 * @return A single key value pair with type generic T.
		 * @throw NoSuchElementException if the current iterator index equals
		 * the number of pairs there are in the set.
		 */
		@Override
		@SuppressWarnings("unchecked")
		public T next() {
			
			if (this.currIndex == ArrayMap.this.numOfMapping) {
				throw new NoSuchElementException("There are no more pairs "
																+ "to get.");
			}
			
			// Get the current key value pairs in iteration
			K key = (K) ArrayMap.this.keyArr[currIndex];
			V value = (V) ArrayMap.this.valArr[currIndex];
			
			// Create the pair
			AbstractMap.SimpleEntry<K,V> pair = 
									new AbstractMap.SimpleEntry<>(key, value);
			
			this.currIndex += 1; // move to next index
			this.isNextCalled = true; // allowed to do remove
			return (T) pair; // return the key value pair
		}
		
		/**
		 * Removes the last key, value pair that was returned in the
		 * {@link ArrayMapEntrySetIterator#next()} method.
		 * 
		 * <p>After the pair is removed the method calls
		 * {@link ArrayMapEntrySetIterator#shiftArrForRemoval} method to shift
		 * all of the pairs down one slot in the arrays. The method updates the
		 * current iterating index field, the number of mappings field for
		 * ArrayMap and the 'isNextCalled' field is set to false.</p>
		 * 
		 * @throw A IllegalStateException if the next method has not yet been
		 * called, or the remove method has already been called after the last
		 * next method.
		 */
		@Override
		public void remove() {
			
			if (!this.isNextCalled) {
				throw new IllegalStateException("Can not remove pair.");
			}

			int prevIndex = this.currIndex - 1; // prev index
			
			// Remove last element next got, key/ value pair
			ArrayMap.this.keyArr[prevIndex] = null;
			ArrayMap.this.valArr[prevIndex] = null;
			
			shiftArrForRemoval(prevIndex); // Shift the pairs down
			
			// Update the currIndex and mapping after removal due to shifting
			this.currIndex -= 1;
			ArrayMap.this.numOfMapping -= 1;
			this.isNextCalled = false; // Change flag back to false	
		}
		
		/**
		 * Shifts the key value pairs down after removal.
		 * 
		 * <p>Suppresses the unchecked exception since it is a known fact that
		 * when a key or value is pulled out of there respective arrays they
		 * are being casted to the right type. Method loops shifting pairs down
		 * and by having the pair ahead that was shifted down be set to
		 * null. Method called in {@link ArrayMapEntrySetIterator#remove()}.</p>
		 * 
		 * @param index A integer of where the shifting needs to start, where
		 * the removal happened.
		 */
		@SuppressWarnings("unchecked")
		private void shiftArrForRemoval(int index) {
			
			int totalNumMapping = ArrayMap.this.numOfMapping;
			
			// Loop over key val pairs starting at removal i and to pairs - 1
			int i = index;
			for (; i < totalNumMapping-1; ++i) {
					
				// Get both key and value from next slot
				K nextKey = (K) ArrayMap.this.keyArr[i+1];
				V nextVal = (V) ArrayMap.this.valArr[i+1];
				
				// Update the current slot with next key and val
				ArrayMap.this.keyArr[i] = nextKey;
				ArrayMap.this.valArr[i] = nextVal;
				
				// Update the next slot with null to not have a copy
				ArrayMap.this.keyArr[i+1] = null;
				ArrayMap.this.valArr[i+1] = null;
			}
		}
	}
}