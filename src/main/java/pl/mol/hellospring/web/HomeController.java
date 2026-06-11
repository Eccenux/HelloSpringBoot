package pl.mol.hellospring.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@Value("${app.main-version}")
	private String version;

	@Value("${app.build-time}")
	private String buildTime;

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("version", version);
		model.addAttribute("buildTime", buildTime);
		return "home";
	}

	@GetMapping("/hello")
	public String hello(Model model) {
		// add attributes to template
		model.addAttribute("userName", "Maciej");
		model.addAttribute("items", java.util.List.of("A", "B", "C"));

		// return template name (without .html)
		return "hello";
	}
}