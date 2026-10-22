/**
 * JUnit test cases to test the code coverage and logic of the ArrayMap.
 * Tests each individually coded method within the ArrayMap and also predefined
 * AbstractMap methods.
 * 
 * <p>Out of 434 lines within ArrayMap 0 of them are missed. The code coverage
 * is at 100%. To see the code coverage click on src -> model and ArrayMap.java
 * states that it is at 100% code coverage.</p>
 * 
 * @author Daniel Shapiro
 * @version 1.0
 */

package testJunit;
import model.ArrayMap;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.NoSuchElementException;

class ArrayMapTest {
	
	/**
	 * Test Case 1: Tests when two of the same keys with different values are
	 * inputs.
	 */
	@Test
	void test1() {
		
		ArrayMap<Integer, Integer> test = new ArrayMap<>();
		
		Integer output1 = test.put(1, 2);
		
		assertEquals(null, output1); // Since first time key appears return null
		
		Integer output2 = test.put(1, 4);
		
		assertEquals(2, output2); // must return the previous value
	}
	
	/**
	 * Test Case 1.1: Tests the doubling of the size of the ArrayMap when more
	 * keys are needs to be stored. Assumes that the default size is 10.
	 */
	@Test
	void test1_1() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		
		String input = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
		for (int i = 0; i < 10; ++i) {
			char currChar = input.charAt(i);
			test.put(currChar, currChar);
		}
		
		// Fill to 10
		System.out.println(test.toString());
		assertEquals(10, test.size()); 
		
		for (int i = 10; i < 20; ++i) {
			char currChar = input.charAt(i);
			test.put(currChar, currChar);
		}
		
		// Fill to 20
		System.out.println(test.toString());
		assertEquals(20, test.size()); 
		
	}
	
	/**
	 * Test Case 1.2: Tests the doubling of the size of the ArrayMap when even 
	 * more keys are needs to be stored. Assumes that the default size is 10.
	 */
	@Test
	void test1_2() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		
		String input = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
		
		for (int i = 0; i < 20; ++i) {
			char currChar = input.charAt(i);
			test.put(currChar, currChar);
		}
		
		// Fill to 20
		System.out.println(test.toString());
		assertEquals(20, test.size()); 
		
		for (int i = 20; i < 36; ++i) {
			char currChar = input.charAt(i);
			test.put(currChar, currChar);
		}
		
		// Fill to 36
		System.out.println(test.toString());
		assertEquals(36, test.size()); 
		
	}
	
	/**
	 * Test Case 2: Tests the size method.
	 */
	@Test 
	void test2() {
		
		ArrayMap<Integer, Integer> test = new ArrayMap<>();
		test.put(1, 2);
		test.put(2, 3);
		test.put(3, 4);
		test.put(3, 6); // Shouldn't change the size
		
		// Should have 3 mappings
		assertEquals(3, test.size());
	}
	
	/**
	 * Test Case 2.1: Tests the size method after a pair is removed.
	 */
	@Test 
	void test2_1() {
		
		ArrayMap<Integer, Integer> test = new ArrayMap<>();
		test.put(1, 2);
		test.put(2, 3);
		test.put(3, 4);
		test.put(3, 6); // Shouldn't change the size
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Integer, Integer>> testSet = test.entrySet();
		Iterator<Entry<Integer, Integer>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.remove(); // remove the first pair
		
		// Should have 2 mappings
		assertEquals(2, test.size());
	}
	
	/**
	 * Test Case 3: Tests the size method for the ArrayMapEntrySet inner class.
	 */
	@Test
	void test3() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		test.put('A', 'E');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		
		assertEquals(2, testSet.size());
	}
	
	/**
	 * Test Case 4: Tests the contains method for ArrayMapEntrySet inner class
	 * using normal input with a key/value pair that exists.
	 */
	@Test
	void test4() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		
		// Create a Simple Entry to test
		AbstractMap.SimpleEntry<Character, Character> entry = 
									new AbstractMap.SimpleEntry<>('A', 'B');
		
		assertEquals(true, testSet.contains(entry));
	}
	
	/**
	 * Test Case 4.1: Tests the contains method for ArrayMapEntrySet inner class
	 * using normal input with a key that does not exist.
	 */
	@Test
	void test4_1() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		
		// Create a Simple Entry to test
		AbstractMap.SimpleEntry<Character, Character> entry = 
									new AbstractMap.SimpleEntry<>('D', 'B');
		
		assertEquals(false, testSet.contains(entry));
	}
	
	/**
	 * Test Case 4.2: Tests the contains method for ArrayMapEntrySet inner class
	 * using normal input when the key exists but the value is incorrect.
	 */
	@Test
	void test4_2() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		
		// Create a Simple Entry to test
		AbstractMap.SimpleEntry<Character, Character> entry = 
									new AbstractMap.SimpleEntry<>('A', 'D');
		
		assertEquals(false, testSet.contains(entry));
	}
	
	/**
	 * Test Case 4.3: Tests the contains method for ArrayMapEntrySet inner class
	 * using an incorrect object type.
	 * 
	 * <p>Test case suppresses the 'unlikely-arg-type' just so we can test with
	 * an incorrect object.</p>
	 */
	@SuppressWarnings("unlikely-arg-type")
	@Test
	void test4_3() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		String entry = "This is not a Simple Entry";
		
		assertEquals(false, testSet.contains(entry));
	}
	
	/**
	 * Test Case 4.4: Tests the contains method for ArrayMapEntrySet inner class
	 * using an Simple Entry with Integers rather than Character key/value.
	 */
	@Test
	void test4_4() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();
		
		// Create a Simple Entry to test
		// Compiler will accept any object no matter the generic type
		AbstractMap.SimpleEntry<Integer, Integer> entry = 
									new AbstractMap.SimpleEntry<>(1, 2);
		
		assertEquals(false, testSet.contains(entry));
	}
	
	/**
	 * Test Case 4.5: Tests the contains method for ArrayMapEntrySet inner class
	 * when null is inputed.
	 */
	@Test
	void test4_5() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet
		Set<Entry<Character, Character>> testSet = test.entrySet();		
		assertEquals(false, testSet.contains(null));
	}
	
	/**
	 * Test Case 5: Tests the next method for the ArrayMapEntrySetIterator
	 * class for just one next.
	 */
	@Test
	void test5() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		AbstractMap.SimpleEntry<Character, Character> correctPair = 
				new AbstractMap.SimpleEntry<>('A', 'B');
		
		assertEquals(correctPair, testIterator.next());
	}
	
	/**
	 * Test Case 5.1: Tests the next method for the ArrayMapEntrySetIterator
	 * class for the 3rd next.
	 */
	@Test
	void test5_1() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.next();
		
		AbstractMap.SimpleEntry<Character, Character> correctPair = 
				new AbstractMap.SimpleEntry<>('C', 'D');
		
		assertEquals(correctPair, testIterator.next());
	}
	
	/**
	 * Test Case 5.2: Tests the next method for the ArrayMapEntrySetIterator
	 * when there are no more next elements.
	 * 
	 * <p>Use (@code assertThrows} to catch the exception so we can do asserts
	 * on it. It takes in a lambda () -> which packages the code I want to test
	 * into an executable that then {@code assertThrows} knows to catch a
	 * certain exception.</p>
	 */
	@Test
	void test5_2() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.next();
		testIterator.next();
		
		// Get the exception
		NoSuchElementException exception = assertThrows(
					NoSuchElementException.class, () -> testIterator.next());
		
		assertEquals("There are no more pairs to get.", exception.getMessage());
	}
	
	/**
	 * Test Case 5.3: Tests the next method for the ArrayMapEntrySetIterator
	 * class when first pair is removed.
	 */
	@Test
	void test5_3() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.remove();
		
		AbstractMap.SimpleEntry<Character, Character> correctPair = 
				new AbstractMap.SimpleEntry<>('B', 'C');
		
		assertEquals(correctPair, testIterator.next());
	}
	
	/**
	 * Test Case 5.4: Tests the next method for the ArrayMapEntrySetIterator
	 * class when last pair is removed.
	 */
	@Test
	void test5_4() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		 
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.next();
		testIterator.next();
		testIterator.remove();
		
		// Get the exception
		NoSuchElementException exception = assertThrows(
					NoSuchElementException.class, () -> testIterator.next());
		
		assertEquals("There are no more pairs to get.", exception.getMessage());
	}
	
	/**
	 * Test Case 5.5: Tests the next method for the ArrayMapEntrySetIterator
	 * class when middle pair is removed.
	 */
	@Test
	void test5_5() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		System.out.println("5.5");
		System.out.println(test.toString());
		testIterator.next();
		testIterator.next();
		testIterator.remove();
		
		System.out.println(test.toString());
		
		AbstractMap.SimpleEntry<Character, Character> correctPair = 
				new AbstractMap.SimpleEntry<>('C', 'D');
		
		assertEquals(correctPair, testIterator.next());
	}
	
	/**
	 * Test Case 6: Tests the hasNext method for ArrayMapEntrySetIterator when
	 * there is a pair next.
	 */
	@Test
	void test6() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next(); // advance once
		
		assertEquals(true, testIterator.hasNext());
	}
	
	/**
	 * Test Case 6.1: Tests the hasNext method for ArrayMapEntrySetIterator when
	 * there is not next pair.
	 */
	@Test
	void test6_1() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next(); // advance once
		
		assertEquals(false, testIterator.hasNext());
	}
	
	/**
	 * Test Case 6.2: Tests the hasNext method for ArrayMapEntrySetIterator when
	 * there was a removal in the middle
	 */
	@Test
	void test6_2() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
	
		testIterator.next(); 
		testIterator.next(); 
		testIterator.remove();
		
		assertEquals(true, testIterator.hasNext());
	}
	
	/**
	 * Test Case 6.3: Tests the hasNext method for ArrayMapEntrySetIterator when
	 * there was a removal at the end.
	 */
	@Test
	void test6_3() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next(); 
		testIterator.next(); 
		testIterator.next(); 
		testIterator.remove(); // remove last next
		
		assertEquals(false, testIterator.hasNext());
	}
	
	/**
	 * Test Case 6.4: Tests the hasNext method for ArrayMapEntrySetIterator when
	 * there was a removal at the beginning.
	 */
	@Test
	void test6_4() {
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next(); 
		testIterator.remove(); // remove last next
		
		assertEquals(true, testIterator.hasNext());
	}
	
	/**
	 * Test Case 7: Tests the remove method for ArrayMapEntrySetIterator when
	 * remove is called and the next method has not been called.
	 */
	@Test
	void test7() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		// Get the exception
		IllegalStateException exception = assertThrows(
				IllegalStateException.class, () -> testIterator.remove());
		
		assertEquals("Can not remove pair.", exception.getMessage());
	}
	
	/**
	 * Test Case 7.1: Tests the remove method for ArrayMapEntrySetIterator when
	 * remove is called twice and seeing if the exception is throw on the second
	 * call.
	 */
	@Test
	void test7_1() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.remove();
		
		// Get the exception
		IllegalStateException exception = assertThrows(
				IllegalStateException.class, () -> testIterator.remove());
		
		assertEquals("Can not remove pair.", exception.getMessage());
	}
	
	/**
	 * Test Case 7.2: Tests the remove method for ArrayMapEntrySetIterator when
	 * remove is called on the first pair.
	 */
	@Test
	void test7_2() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.remove();
		
		String afterRMVEStr = "{B=C, C=D}";
		assertEquals(afterRMVEStr, test.toString());
	}
	
	/**
	 * Test Case 7.3: Tests the remove method for ArrayMapEntrySetIterator when
	 * remove is called on the last pair.
	 */
	@Test
	void test7_3() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.next();
		testIterator.next();
		testIterator.remove();
		
		String afterRMVEStr = "{A=B, B=C}";
		assertEquals(afterRMVEStr, test.toString());
	}
	
	/**
	 * Test Case 7.4: Tests the remove method for ArrayMapEntrySetIterator when
	 * remove is called on the middle pair.
	 */
	@Test
	void test7_4() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		// Get the ArrayMapEntrySet and ArrayMapEntrySetIterator
		Set<Entry<Character, Character>> testSet = test.entrySet();
		Iterator<Entry<Character, Character>> testIterator = testSet.iterator();
		
		testIterator.next();
		testIterator.next();
		testIterator.remove();
		
		String afterRMVEStr = "{A=B, C=D}"; 
		assertEquals(afterRMVEStr, test.toString());
	}
	
	/**
	 * Test Case 8: Tests the concrete get method from AbstractMap when there is
	 * a key value pair in ArrayMap.
	 */
	@Test
	void test8() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		assertEquals('C', test.get('B'));
	}
	
	/**
	 * Test Case 8.1: Tests the concrete get method from AbstractMap when there
	 * is not a key value pair in ArrayMap.
	 */
	@Test
	void test8_1() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		assertEquals(null, test.get('D'));
	}
	
	/**
	 * Test Case 8.2: Tests the concrete containsKey method from AbstractMap
	 * when the key does exists from AbstractMap.
	 */
	@Test
	void test8_2() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		assertEquals(true, test.containsKey('A'));
	}
	
	/**
	 * Test Case 8.3: Tests the concrete containsKey method from AbstractMap
	 * when the key does not exists from AbstractMap.
	 */
	@Test
	void test8_3() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		assertEquals(false, test.containsKey('D'));
	}
	
	/**
	 * Test Case 8.4: Tests the concrete containsValue method from AbstractMap
	 * when the value does exists from AbstractMap.
	 */
	@Test
	void test8_4() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'C');
		
		assertEquals(true, test.containsValue('C'));
	}
	
	/**
	 * Test Case 8.5: Tests the concrete containsValue method from AbstractMap
	 * when the value does not exists from AbstractMap.
	 */
	@Test
	void test8_5() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		assertEquals(false, test.containsValue('A'));
	}
	
	/**
	 * Test Case 8.6: Tests the concrete equal method from AbstractMap when two
	 * ArrayMaps have the same key value pairs.
	 */
	@Test
	void test8_6() {
		
		ArrayMap<Character, Character> test1 = new ArrayMap<>();
		test1.put('A', 'B');
		test1.put('B', 'C');
		test1.put('C', 'D');
		
		ArrayMap<Character, Character> test2 = new ArrayMap<>();
		test2.put('A', 'B');
		test2.put('B', 'C');
		test2.put('C', 'D');
		
		assertEquals(true, test1.equals(test2));
	}
	
	/**
	 * Test Case 8.7: Tests the concrete equal method from AbstractMap when two
	 * ArrayMaps have do not same key value pairs.
	 */
	@Test
	void test8_7() {
		
		ArrayMap<Character, Character> test1 = new ArrayMap<>();
		test1.put('A', 'B');
		test1.put('B', 'C');
		test1.put('C', 'D');
		
		ArrayMap<Character, Character> test2 = new ArrayMap<>();
		test2.put('A', 'C');
		test2.put('B', 'C');
		test2.put('C', 'D');
		
		assertEquals(false, test1.equals(test2));
	}
	
	/**
	 * Test Case 8.8: Tests the concrete isEmpty method from AbstractMap when
	 * ArrayMap has no key value pairs.
	 */
	@Test
	void test8_8() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		assertEquals(true, test.isEmpty());
	}
	
	/**
	 * Test Case 8.9: Tests the concrete isEmpty method from AbstractMap when
	 * ArrayMap has key value pairs.
	 */
	@Test
	void test8_9() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		assertEquals(false, test.isEmpty());
	}
	
	/**
	 * Test Case 8.10: Tests the concrete keySet method from AbstractMap.
	 */
	@Test
	void test8_10() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		HashSet<Character> trueKeySet = new HashSet<>();
		trueKeySet.add('C');
		trueKeySet.add('B');
		trueKeySet.add('A');
		
		assertEquals(trueKeySet, test.keySet());
	}
	
	/**
	 * Test Case 8.11: Tests the concrete value method from AbstractMap.
	 */
	@Test
	void test8_11() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		
		List<Character> charList = new ArrayList<>();
		charList.add('B');
		charList.add('C');
		charList.add('D');
		
		// Test to see if all of elements in charList are in test.values()
		assertTrue(charList.containsAll(test.values()));
	}
	
	/**
	 * Test Case 8.12: Tests the concrete remove method from AbstractMap when
	 * the key value pair is in the ArrayMap.
	 */
	@Test
	void test8_12() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		assertEquals('B', test.remove('A'));
	}
	
	/**
	 * Test Case 8.13: Tests the concrete remove method from AbstractMap when
	 * the key value pair is not in the ArrayMap.
	 */
	@Test
	void test8_13() {
		
		ArrayMap<Character, Character> test = new ArrayMap<>();
		test.put('A', 'B');
		test.put('B', 'C');
		test.put('C', 'D');
		assertEquals(null, test.remove('D'));
	}
}
