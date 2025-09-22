package com.onlineshop.order;

import com.onlineshop.product.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	private Order order;

	@ManyToOne(optional = false)
	private Product product;

	private Integer quantity;
	private Double priceAtPurchase;
}
