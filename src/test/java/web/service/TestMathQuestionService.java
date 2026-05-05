package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testAddCorrect() {
		Assert.assertEquals(3.0, MathQuestionService.add("1", "2"), 0.01);
	}

	@Test
	public void testAddNegative() {
		Assert.assertEquals(-1.0, MathQuestionService.add("1", "-2"), 0.01);
	}

	@Test(expected = NumberFormatException.class)
	public void testAddInvalidInput() {
		MathQuestionService.add("a", "2");
	}

	@Test(expected = NumberFormatException.class)
	public void testAddEmptyInput() {
		MathQuestionService.add("", "2");
	}

	@Test
	public void testSubtractCorrect() {
		Assert.assertEquals(1.0, MathQuestionService.subtract("3", "2"), 0.01);
	}

	@Test
	public void testMultiplyCorrect() {
		Assert.assertEquals(6.0, MathQuestionService.multiply("2", "3"), 0.01);
	}
}