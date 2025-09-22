package com.onlineshop.util;

import com.onlineshop.product.Product;
import com.onlineshop.product.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataSeeder implements CommandLineRunner {
	private final ProductRepository products;
	public DataSeeder(ProductRepository products) { this.products = products; }

	@Override public void run(String... args) {
		if (products.count() > 0) return;
		products.saveAll(List.of(
			Product.builder().title("Smartphone Pro 128GB").category("electronics").brand("XPhone").price(899.0).rating(4.7).image("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9").build(),
			Product.builder().title("4K Smart TV 55\"").category("electronics").brand("VisionX").price(499.0).rating(4.2).image("https://images.unsplash.com/photo-1583224964205-24d1aee86df8").build(),
			Product.builder().title("Ultrabook 14\"").category("electronics").brand("NotePro").price(1099.0).rating(4.4).image("https://images.unsplash.com/photo-1517336714731-489689fd1ca8").build(),
			Product.builder().title("Men's Denim Jacket").category("fashion").brand("UrbanWear").price(59.0).rating(4.1).image("https://images.unsplash.com/photo-1490481651871-ab68de25d43d").build()
		));
	}
}
