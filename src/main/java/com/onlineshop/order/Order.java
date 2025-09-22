package com.onlineshop.order;

import com.onlineshop.user.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;

@Entity @Table(name="orders")
public class Order {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	private User user;

	private Instant createdAt;

	private String shipName;
	private String shipAddress;
	private String shipCity;
	private String paymentMethod;
	private String paymentRef;

	private Double total;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItem> items;

	// Constructors
	public Order() {}
	
	public Order(Long id, User user, Instant createdAt, String shipName, String shipAddress, String shipCity, String paymentMethod, String paymentRef, Double total, List<OrderItem> items) {
		this.id = id;
		this.user = user;
		this.createdAt = createdAt;
		this.shipName = shipName;
		this.shipAddress = shipAddress;
		this.shipCity = shipCity;
		this.paymentMethod = paymentMethod;
		this.paymentRef = paymentRef;
		this.total = total;
		this.items = items;
	}

	// Getters and Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }
	public Instant getCreatedAt() { return createdAt; }
	public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
	public String getShipName() { return shipName; }
	public void setShipName(String shipName) { this.shipName = shipName; }
	public String getShipAddress() { return shipAddress; }
	public void setShipAddress(String shipAddress) { this.shipAddress = shipAddress; }
	public String getShipCity() { return shipCity; }
	public void setShipCity(String shipCity) { this.shipCity = shipCity; }
	public String getPaymentMethod() { return paymentMethod; }
	public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
	public String getPaymentRef() { return paymentRef; }
	public void setPaymentRef(String paymentRef) { this.paymentRef = paymentRef; }
	public Double getTotal() { return total; }
	public void setTotal(Double total) { this.total = total; }
	public List<OrderItem> getItems() { return items; }
	public void setItems(List<OrderItem> items) { this.items = items; }

	// Builder pattern implementation
	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private User user;
		private Instant createdAt;
		private String shipName;
		private String shipAddress;
		private String shipCity;
		private String paymentMethod;
		private String paymentRef;
		private Double total;
		private List<OrderItem> items;

		public Builder user(User user) {
			this.user = user;
			return this;
		}

		public Builder createdAt(Instant createdAt) {
			this.createdAt = createdAt;
			return this;
		}

		public Builder shipName(String shipName) {
			this.shipName = shipName;
			return this;
		}

		public Builder shipAddress(String shipAddress) {
			this.shipAddress = shipAddress;
			return this;
		}

		public Builder shipCity(String shipCity) {
			this.shipCity = shipCity;
			return this;
		}

		public Builder paymentMethod(String paymentMethod) {
			this.paymentMethod = paymentMethod;
			return this;
		}

		public Builder paymentRef(String paymentRef) {
			this.paymentRef = paymentRef;
			return this;
		}

		public Builder total(Double total) {
			this.total = total;
			return this;
		}

		public Builder items(List<OrderItem> items) {
			this.items = items;
			return this;
		}

		public Order build() {
			Order order = new Order();
			order.user = this.user;
			order.createdAt = this.createdAt;
			order.shipName = this.shipName;
			order.shipAddress = this.shipAddress;
			order.shipCity = this.shipCity;
			order.paymentMethod = this.paymentMethod;
			order.paymentRef = this.paymentRef;
			order.total = this.total;
			order.items = this.items;
			return order;
		}
	}
}
