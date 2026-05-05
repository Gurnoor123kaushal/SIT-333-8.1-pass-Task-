package web.service;

public class MathQuestionService {

	public static double add(String number1, String number2) {
		return Double.parseDouble(number1) + Double.parseDouble(number2);
	}

	public static double subtract(String number1, String number2) {
		return Double.parseDouble(number1) - Double.parseDouble(number2);
	}

	public static double multiply(String number1, String number2) {
		return Double.parseDouble(number1) * Double.parseDouble(number2);
	}
}