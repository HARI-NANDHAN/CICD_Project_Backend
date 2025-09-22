package com.onlineshop.order;

import com.onlineshop.product.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderItem {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	private Order order;

	@ManyToOne(optional = false)
	private Product product;

	private Integer quantity;
	private Double priceAtPurchase;

	// Builder pattern implementation
	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private Order order;
		private Product product;
		private Integer quantity;
		private Double priceAtPurchase;

		public Builder order(Order order) {
			this.order = order;
			return this;
		}

		public Builder product(Product product) {
			this.product = product;
			return this;
		}

		public Builder quantity(Integer quantity) {
			this.quantity = quantity;
			return this;
		}

		public Builder priceAtPurchase(Double priceAtPurchase) {
			this.priceAtPurchase = priceAtPurchase;
			return this;
		}

		public OrderItem build() {
			OrderItem orderItem = new OrderItem();
			orderItem.order = this.order;
			orderItem.product = this.product;
			orderItem.quantity = this.quantity;
			orderItem.priceAtPurchase = this.priceAtPurchase;
			return orderItem;
		}
	}
}
