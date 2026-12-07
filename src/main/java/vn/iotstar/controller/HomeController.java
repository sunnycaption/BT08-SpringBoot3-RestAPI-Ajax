package vn.iotstar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Tra ve cac view Thymeleaf. Du lieu duoc nap bang AJAX goi toi /api/category va /api/product
 */
@Controller
public class HomeController {

	@GetMapping("/")
	public String index() {
		return "index";
	}

	@GetMapping("/categories")
	public String categories() {
		return "category";
	}

	@GetMapping("/products")
	public String products() {
		return "product";
	}
}
