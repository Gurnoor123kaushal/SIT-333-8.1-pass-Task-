package web.handler;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

	@GetMapping("/")
	public String welcome() {
		return "view-welcome";
	}

	@GetMapping("/login")
	public String loginView() {
		return "view-login";
	}

	@PostMapping("/login")
	public RedirectView login(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");

		if (LoginService.login(username, password, dob)) {
			return new RedirectView("/q1", true);
		} else {
			redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
			return new RedirectView("/login", true);
		}
	}

	@GetMapping("/q1")
	public String q1View() {
		return "view-q1";
	}

	@PostMapping("/q1")
	public RedirectView q1(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		if (number1 == null || number2 == null || resultUser == null ||
			number1.isEmpty() || number2.isEmpty() || resultUser.isEmpty()) {

			redirectAttributes.addFlashAttribute("message", "Please enter all values.");
			return new RedirectView("/q1", true);
		}

		double correct = MathQuestionService.add(number1, number2);
		double user = Double.parseDouble(resultUser);

		if (correct == user) {
			return new RedirectView("/q2", true);
		} else {
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
			return new RedirectView("/q1", true);
		}
	}

	@GetMapping("/q2")
	public String q2View() {
		return "view-q2";
	}

	@PostMapping("/q2")
	public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		if (number1 == null || number2 == null || resultUser == null ||
			number1.isEmpty() || number2.isEmpty() || resultUser.isEmpty()) {

			redirectAttributes.addFlashAttribute("message", "Please enter all values.");
			return new RedirectView("/q2", true);
		}

		double correct = MathQuestionService.subtract(number1, number2);
		double user = Double.parseDouble(resultUser);

		if (correct == user) {
			return new RedirectView("/q3", true);
		} else {
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
			return new RedirectView("/q2", true);
		}
	}

	@GetMapping("/q3")
	public String q3View() {
		return "view-q3";
	}

	@PostMapping("/q3")
	public RedirectView q3(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		if (number1 == null || number2 == null || resultUser == null ||
			number1.isEmpty() || number2.isEmpty() || resultUser.isEmpty()) {

			redirectAttributes.addFlashAttribute("message", "Please enter all values.");
			return new RedirectView("/q3", true);
		}

		double correct = MathQuestionService.multiply(number1, number2);
		double user = Double.parseDouble(resultUser);

		if (correct == user) {
			redirectAttributes.addFlashAttribute("message", "All questions completed!");
		} else {
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}

		return new RedirectView("/q3", true);
	}
}