package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker checker;

	@Before
	public void setup() {
		checker = new SpellChecker();
		
	}

	@Test
	public void test() {
	

		//call the method

		int words = checker.getNumberOfWords();

		// use assertions to verify the results
		assertEquals(0, words);
	}

	@Test
	public void testAddWord() {

		int items1 = checker.getNumberOfWords();

		checker.addItem("word");

		int items2 = checker.getNumberOfWords();

		assertEquals(items2, items1 + 1);
	}
	
	@Test
	public void testCheckDuplicate() {

		checker.addItem("word");
		checker.addItem("word");

		int items = checker.getNumberOfWords();

		assertEquals(items, 1);

	}

	@Test
	public void testSpellCorrectly() {
		checker.addItem("word");
		String check = checker.checkSpell("word");

		assertEquals(check, "correctly spelled");
	}

	@Test
	public void testSpellIncorrectly() {
		checker.addItem("word");
		String check = checker.checkSpell("werd");

		assertEquals(check, "incorrectly spelled");
	}

	@Test
	public void testSpellCaseInsensitiv() {
		checker.addItem("word");
		String check = checker.checkSpell("WoRd");

		assertEquals(check, "correctly spelled");
	}

	@Test
	public void testSpellAutocorrect() {
		checker.addItem("bank");
		String suggest = checker.suggest("bamk");

		assertEquals(suggest, "bank");
	}

	@Test
	public void testSpellAutocorrectCorrect() {
		checker.addItem("bank");
		String suggest = checker.suggest("bank");

		assertEquals(suggest, "bank");
	}

	//If a spellchecker is cleared, it should indicate that there are 0 words when checking the word count.

	@Test
	public void testClear() {
		checker.addItem("Hello");
		checker.addItem("my");
		checker.addItem("name");
		checker.addItem("is");
		checker.addItem("Emmett");
		checker.addItem("Dennis");

		checker.clear();

		int items = checker.getNumberOfWords();

		assertEquals(items, 0);

	}
	
	//checker should subtract the count when a word is removed.

	@Test
	public void testSpellDoesNotExist() {
		checker.addItem("word");

		int count1 = checker.getNumberOfWords();

		checker.removeItem("word");

		int count2 = checker.getNumberOfWords();

		assertEquals(count1, count2);
	}

}
