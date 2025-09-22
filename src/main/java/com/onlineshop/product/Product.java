package com.onlineshop.product;

import jakarta.persistence.*;

@Entity
public class Product {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;
	private String category;
	private String brand;
	private Double price;
	private Double rating;
	private String image;

	// Constructors
	public Product() {}
	
	public Product(Long id, String title, String category, String brand, Double price, Double rating, String image) {
		this.id = id;
		this.title = title;
		this.category = category;
		this.brand = brand;
		this.price = price;
		this.rating = rating;
		this.image = image;
	}

	// Getters and Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getCategory() { return category; }
	public void setCategory(String category) { this.category = category; }
	public String getBrand() { return brand; }
	public void setBrand(String brand) { this.brand = brand; }
	public Double getPrice() { return price; }
	public void setPrice(Double price) { this.price = price; }
	public Double getRating() { return rating; }
	public void setRating(Double rating) { this.rating = rating; }
	public String getImage() { return image; }
	public void setImage(String image) { this.image = image; }

	// Builder pattern implementation
	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private String title;
		private String category;
		private String brand;
		private Double price;
		private Double rating;
		private String image;

		public Builder title(String title) {
			this.title = title;
			return this;
		}

		public Builder category(String category) {
			this.category = category;
			return this;
		}

		public Builder brand(String brand) {
			this.brand = brand;
			return this;
		}

		public Builder price(Double price) {
			this.price = price;
			return this;
		}

		public Builder rating(Double rating) {
			this.rating = rating;
			return this;
		}

		public Builder image(String image) {
			this.image = image;
			return this;
		}

		public Product build() {
			Product product = new Product();
			product.title = this.title;
			product.category = this.category;
			product.brand = this.brand;
			product.price = this.price;
			product.rating = this.rating;
			product.image = this.image;
			return product;
		}
	}
}
