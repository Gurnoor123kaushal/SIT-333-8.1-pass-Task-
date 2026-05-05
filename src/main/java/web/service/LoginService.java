package web.service;

public class LoginService {

	public static boolean login(String username, String password, String dob) {

		if ("gurnoor".equals(username) && "gurnoor_pass".equals(password)) {
			return true;
		}

		return false;
	}
}