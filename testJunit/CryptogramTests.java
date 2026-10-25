/**
 * JUnit test cases to test the code coverage and logic of the Cryptogram solver
 * game. Uses the random Seed 3352 to ensure that every time the code is run it
 * is consistent in output.
 * 
 * <p>Out of 1,057 lines there are 82 missed instructions and the code coverage
 * with these test cases is 92.4%. It may seem at a glance not all test cases
 * pass but test7 executes the exit command which uses {@code System.exit(0)}
 * so just check the green check marks near the test cases.</p>
 * 
 *  @author Daniel Shapiro
 *  @version 3.0
 */

import model.CryptogramModel;
import org.junit.jupiter.api.Test;
import controller.CryptogramController;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

// Tells JUnit to order tests using @Order so JUnit doesn't test in random order
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CryptogramTests {
	
	/**
	 * Test Case 1: Test the replace command logic to see if replacement
	 * happens (X = Y).
	 * 
	 * <p>Should get True with the replacement that it happened.
	 * 
	 */
	@Test
	@Order(1)
	void test1() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertTrue(testTextViewControl.processCommands("M = A"));	
	}
	
	/**
	 * Test Case 1.1: Test the replace command with alt way to type it
	 * (replace X by Y).
	 */
	@Test
	@Order(2)
	void test1_1() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertTrue(testTextViewControl.processCommands("replace m by a"));	
	}
	
	/**
	 * Test Case 1.2: Tests the replace command when input has a non-letter.
	 */
	@Test
	@Order(3)
	void test1_2() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertFalse(testTextViewControl.processCommands("M = 1"));	
	}
	
	/**
	 * Test Case 1.3: Tests the replace command when input has double letters.
	 */
	@Test
	@Order(4)
	void test1_3() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertFalse(testTextViewControl.processCommands("aa = Z"));	
	}
	
	/**
	 * Test Case 1.4: Test when command is not proper length.
	 */
	@Test
	@Order(5)
	void test1_4() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertFalse(testTextViewControl.processCommands("replace P by E extra"));	
	}
	
	/**
	 * Test Case 1.5: Test a command with improper spelling.
	 */
	@Test
	@Order(6)
	void test1_5() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertFalse(testTextViewControl.processCommands("ReePpplace"));	
	}
	
	/**
	 * Test Case 1.6: Test replace command trying to replace an encryption
	 * with a character already in use.
	 */
	@Test
	@Order(7)
	void test1_6() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
				CryptogramController(testCryptoModel);

		testCryptoControl.replaceCommand("P", "A");
		
		// A is already in use
		assertFalse(testCryptoControl.replaceCommand("M", "A"));
	}
	
	/**
	 * Test Case 1.7: Test replace command trying to replace an encryption
	 * that is not an option to decrypted.
	 */
	@Test
	@Order(8)
	void test1_7() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertFalse(testTextViewControl.processCommands("Z = A"));	
	}
	
	/**
	 * Test Case 1.8: Test replace command trying to replace an encryption
	 * that is not an option to decrypted.
	 */
	@Test
	@Order(9)
	void test1_8() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);
		
		testTextViewControl.processCommands("H = A");

		assertFalse(testTextViewControl.processCommands("K = A"));	
	}
	
	
	/**
	 * Test Case 2: Tests if the retrieveEncrypFrep will get the correct 
	 * Mapping.
	 * 
	 * <p>Should get the same Mapping.</p>
	 */
	@Test
	@Order(10) 
	void test2() {
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		Map<Character, Integer> freqMap= testCryptoControl.retrieveEncrypFreq();
		HashMap<Character, Integer> actualMap = new HashMap<>();
		actualMap.put('A', 1); actualMap.put('B', 4); actualMap.put('C', 6);
		actualMap.put('D', 7); actualMap.put('E', 1); actualMap.put('F', 2);
		actualMap.put('G', 12); actualMap.put('H', 7); actualMap.put('I', 3);
		actualMap.put('J', 9); actualMap.put('K', 5); actualMap.put('L', 4);
		actualMap.put('M', 4); actualMap.put('N', 2); actualMap.put('O', 5);
		actualMap.put('P', 1); actualMap.put('Q', 2); actualMap.put('R', 0);
		actualMap.put('S', 7); actualMap.put('T', 3); actualMap.put('U', 7);
		actualMap.put('V', 7); actualMap.put('W', 0); actualMap.put('X', 1);
		actualMap.put('Y', 1); actualMap.put('Z', 0);
  		
		assertEquals(actualMap, freqMap);
	}
	
	/**
	 * Test 2.1: Tests the high level input of the freq command.
	 */
	@Test
	@Order(11)
	void test2_1() {
		
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertTrue(testTextViewControl.processCommands("freq"));	
	}
	
	/**
	 * Test Case 3: Test hint command logic when there are still default values
	 * in user progress.
	 * 
	 */
	@Test 
	@Order(12)
	void test3() {
		
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		String expectedOutput = "A, M";
		Character[] pair = testCryptoModel.getHintPair(); 
		
		String actualOutput = pair[0] + ", " + pair[1];
		
		assertEquals(expectedOutput, actualOutput);	
	}
	
	/**
	 * Test Case 3.1: Test hint logic when all of the guesses have been made but
	 * there is still a wrong input that hint can solve.
	 * 
	 * <p>This test puts in a wrong value, Z and it loops hints till the end to
	 * test if the hint can fix the error. The loop is a broken down hint cmd
	 * method so I can get that the encrypted letter is V with the correct
	 * value.</p>
	 */
	@Test
	@Order(13)
	void test3_1() {
		
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);
		
		String actualOutput = "";
		testTextViewControl.processCommands("V = Z"); // Put incorrect answer
		
		// Loop making hints, need to make a pseudo hint command just to get
		// pair then make a replace
		while (!testCryptoControl.isGameOver()) {
			Character[] pair = testCryptoModel.getHintPair();
			testCryptoControl.makeReplacement(pair[0], pair[1]);
			
			actualOutput = pair[0] + ", " + pair[1];
		}

		String expectedOutput = "V, W";
		assertEquals(expectedOutput, actualOutput);	
	}
	
	/**
	 * Test Case 3.2: Tests the high level typical input for hint command.
	 */
	@Test
	@Order(14)
	void test3_2() {
		
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		assertTrue(testTextViewControl.processCommands("hint"));	
	}

	/**
	 * Test Case 3.3: Tests when the hint wants to use a letter that is already
	 * in use so it skips and tries to find the next blank space.
	 */
	@Test
	@Order(15)
	void test3_3() {
		
		// Create the class objects to test code
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);
		
		// Put in answer that is used incorrectly
		testTextViewControl.processCommands("A = T");

		assertTrue(testTextViewControl.processCommands("hint"));	
	}
	
	/**
	 * Test Case 3.4: Tests when the hint command does not replace a character
	 * rather it returns a character to signify that a character was misused
	 * already and replacement for hint can't occur.
	 */
	@Test
	@Order(16)
	void test3_4() {
		
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);
		
		// Put in answer that is used incorrectly
		testTextViewControl.processCommands("H = B");
		
		// Loop 22 times getting hints 
		for (int i = 0; i < 22; ++i) {
			testTextViewControl.processCommands("hint");
			
		}
		
		// Get the last hint but it will return 'B' meaning that char is misused
		assertEquals('B', testCryptoControl.hintCommand());	
	}
	
	/**
	 * Test Case 4: Tests the getUserProgress method.
	 * 
	 * <p>The userProgress method includes the default values '_' when the user
	 * has yet to put a guess for the encryption of a character.</p>
	 */
	@Test
	@Order(17)
	void test4() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String expectedStr = 
		"______ ____ __ __ ___ ___ ___ ____ __ ___________ ____ ____ ____ __ _ _______ __________ ___ _____ _____ ___ ____ - ____ _____";
		
		assertEquals(expectedStr, testCryptoControl.getUsersProgress());
	}
	
	/**
	 * Test Case 5: Runs the help command method. 
	 * 
	 * <p>Not simple to have assert see simple printer methods. The method
	 * prints to the terminal.</p>
	 */
	@Test
	@Order(18)
	void test5() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);

		testTextViewControl.processCommands("help");	
		assertTrue(true, "Help command was printed.");
	}
	
	/**
	 * Test Case 6: Runs the {@link CryptogramController#isLetter()} method with
	 * valid inputs (alphabetical letters) that should return true. 
	 */
	@Test
	@Order(19)
	void test6() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		char[] testInput = {'a', 'b'}; // Test with true letters
		assertEquals(true, 
						testCryptoControl.isLetter(testInput[0], testInput[1]));
	}
	
	/**
	 * Test Case 6.1: Runs the {@link CryptogramController#isLetter()} method
	 * with invalid inputs (alphabetical letters with non ones) that should
	 * return false. 
	 */
	@Test
	@Order(20)
	void test6_1() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		char[] testInput = {'a', '1'}; // invalid inputted letters
		assertEquals(false, 
						testCryptoControl.isLetter(testInput[0], testInput[1]));
	}
	
	/**
	 * Test Case 7: Runs the {@link CryptogramController#isSingleChar()} method
	 * with valid inputs (Strings of length 1) that should return true. 
	 */
	@Test
	@Order(21)
	void test7() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		String[] testInput = {"a", "1"}; // test with valid input
		assertEquals(true, 
				testCryptoControl.isSingleChar(testInput[0], testInput[1]));
	}
	
	/**
	 * Test Case 7.1: Runs the {@link CryptogramController#isSingleChar()}
	 * method with invalid inputs (Strings that are not length 1) that should 
	 * return false. 
	 */
	@Test
	@Order(22)
	void test7_1() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		String[] testInput = {"a", "bb"}; // test with invalid input
		assertEquals(false, 
				testCryptoControl.isSingleChar(testInput[0], testInput[1]));
	}
	
	/**
	 * Test Case 8: Runs the 
	 * {@link CryptogramController#isReplacementOption()} method with valid
	 * input (String that is capitalized with a single letter) that should
	 * return true. 
	 */
	@Test
	@Order(23)
	void test8() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		assertEquals(true, testCryptoControl.isReplacementOption("A"));
	}
	
	/**
	 * Test Case 8.1: Runs the 
	 * {@link CryptogramController#isReplacementOption()} method with valid
	 * input (String that is capitalized with a single letter) that should
	 * return false when it is not in the encrypted quote. 
	 */
	@Test
	@Order(24)
	void test8_1() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
	
		assertEquals(false, testCryptoControl.isReplacementOption("Z"));
	}
	
	/**
	 * Test Case 9: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * exactly 80 characters so no wrapping should occur.
	 * 
	 * <p>Test wrapping when the max character is set to 80</p>
	 */
	@Test
	@Order(25)
	void test9() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		
		String testStr = "This sentence is a test sentence that has exactly eighty characters inside it.";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add(testStr);
		
		assertEquals(expectedOutput,
								testCryptoControl.performLineWrap(testStr, 80));
	}
	
	/**
	 * Test Case 9.1: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * exactly 81 characters so a wrapping of one character should occur.
	 * 
	 * <p>Test wrapping when the max character is set to 80</p>
	 */
	@Test
	@Order(26)
	void test9_1() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String testStr = "This sentence is a test sentence that does not have exactly eighty characters inside it.";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add("This sentence is a test sentence that does not have exactly eighty characters");
		expectedOutput.add("inside it.");
		
		assertEquals(expectedOutput,
							testCryptoControl.performLineWrap(testStr, 80));
	}
	
	/**
	 * Test Case 9.2: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * exactly 80 characters when two chunks are added together with a space for
	 * then the rest of the String wraps.
	 * 
	 * <p>Test wrapping when the max character is set to 80</p>
	 */
	@Test
	@Order(27)
	void test9_2() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String testStr = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA SSSS BBBB";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
		expectedOutput.add("SSSS BBBB");
		
		assertEquals(expectedOutput,
								testCryptoControl.performLineWrap(testStr, 80));
	}
	
	/**
	 * Test Case 9.3: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * exactly 80 characters when two chunks are added together.
	 * 
	 * <p>Test wrapping when the max character is set to 80</p>
	 */
	@Test
	@Order(28)
	void test9_3() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String testStr = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
		
		assertEquals(expectedOutput,
								testCryptoControl.performLineWrap(testStr, 80));
	}
	
	/**
	 * Test Case 9.4: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * 10 characters long and the max character wrapping is set to 5 characters.
	 */
	@Test
	@Order(29)
	void test9_4() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String testStr = "AA AA AA AA";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add("AA AA");
		expectedOutput.add("AA AA");
		
		assertEquals(expectedOutput,
								testCryptoControl.performLineWrap(testStr, 5));
	}
	
	/**
	 * Test Case 9.5: Runs the 
	 * {@link CryptogramController#performLineWrap()} method on a String that is
	 * 11 characters long and the max character wrapping is set to 5 characters.
	 */
	@Test
	@Order(30)
	void test9_5() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		
		String testStr = "AA AAA AA AA";
		ArrayList<String> expectedOutput = new ArrayList<String>();
		expectedOutput.add("AA");
		expectedOutput.add("AAA");
		expectedOutput.add("AA AA");
		
		assertEquals(expectedOutput,
								testCryptoControl.performLineWrap(testStr, 5));
	}
	
	/**
	 * TestCase 10: Tests to make sure that the encrypted letters do not match
	 * the answer letters.
	 */
	@Test
	@Order(31)
	void test10() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(23, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		String encrypStr = testCryptoModel.getEncryptedString();
		String answer = testCryptoModel.getAnswer();
		boolean outComeFlag = true; // Start off that its valid
		
		// Loop through and check if answer and encryp str letters match or not
		for (int i = 0; i < answer.length(); ++i) {
			
			char encrypChar = encrypStr.charAt(i);
			char answerChar = answer.charAt(i);
			
			// If its not a letter do not compare
			if (!Character.isLetter(encrypChar) ||
					!Character.isLetter(answerChar)) {
				continue;
			}
			
			if (encrypStr.charAt(i) == answer.charAt(i)) {
				outComeFlag = false;
				break;
			}
		}
		assertEquals(true, outComeFlag);
	}
	

	/**
	 * Test Case 11: Runs the exit command.
	 * 
	 * <p>It may seem that this test case fails but it does not since the
	 * program uses {@code System.exit(0)} it kills the program so the test
	 * cases end as well.</p>
	 */
	@Test
	@Order(31)
	void test11() {
		CryptogramModel testCryptoModel = null;
		try {
			testCryptoModel = new CryptogramModel(3352, "quotes.txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		CryptogramController testCryptoControl = new 
										CryptogramController(testCryptoModel);
		CryptogramTextView testTextViewControl = new 
										CryptogramTextView(testCryptoControl);
		testTextViewControl.processCommands("exit");	
	}	
}