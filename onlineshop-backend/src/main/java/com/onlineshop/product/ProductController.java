package com.onlineshop.product;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductRepository repo;
	public ProductController(ProductRepository repo) { this.repo = repo; }

	@GetMapping public List<Product> all() { return repo.findAll(); }
	@GetMapping("/category/{cat}") public List<Product> byCategory(@PathVariable String cat) {
		return repo.findByCategory(cat);
	}
}
