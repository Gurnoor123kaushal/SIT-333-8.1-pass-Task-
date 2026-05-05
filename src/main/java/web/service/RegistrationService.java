package web.service;

public class RegistrationService {

	public static boolean register(String fName, String lName, String email, String dob) {

		if (fName == null || lName == null || email == null || dob == null ||
			fName.isEmpty() || lName.isEmpty() || email.isEmpty() || dob.isEmpty()) {
			return false;
		}

		System.out.println("First name: " + fName);
		System.out.println("Last name: " + lName);
		System.out.println("Email: " + email);
		System.out.println("DOB: " + dob);

		return true;
	}
}