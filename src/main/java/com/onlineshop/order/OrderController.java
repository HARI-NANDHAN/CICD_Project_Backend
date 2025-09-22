package com.onlineshop.order;

import com.onlineshop.product.ProductRepository;
import com.onlineshop.user.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	private final OrderRepository orderRepo;
	private final ProductRepository productRepo;
	private final UserRepository userRepo;

	public OrderController(OrderRepository orderRepo, ProductRepository productRepo, UserRepository userRepo) {
		this.orderRepo = orderRepo; this.productRepo = productRepo; this.userRepo = userRepo;
	}

	public static class OrderItemReq {
		private Long productId;
		private Integer quantity;
		
		public OrderItemReq() {}
		
		public OrderItemReq(Long productId, Integer quantity) {
			this.productId = productId;
			this.quantity = quantity;
		}
		
		public Long getProductId() { return productId; }
		public void setProductId(Long productId) { this.productId = productId; }
		public Integer getQuantity() { return quantity; }
		public void setQuantity(Integer quantity) { this.quantity = quantity; }
	}

	public static class OrderReq {
		private String name;
		private String address;
		private String city;
		private String paymentMethod;
		private String paymentRef;
		private List<OrderItemReq> items;
		
		public OrderReq() {}
		
		public String getName() { return name; }
		public void setName(String name) { this.name = name; }
		public String getAddress() { return address; }
		public void setAddress(String address) { this.address = address; }
		public String getCity() { return city; }
		public void setCity(String city) { this.city = city; }
		public String getPaymentMethod() { return paymentMethod; }
		public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
		public String getPaymentRef() { return paymentRef; }
		public void setPaymentRef(String paymentRef) { this.paymentRef = paymentRef; }
		public List<OrderItemReq> getItems() { return items; }
		public void setItems(List<OrderItemReq> items) { this.items = items; }
	}

	@PostMapping
	public Map<String, Object> create(@AuthenticationPrincipal UserDetails principal, @RequestBody OrderReq req) {
		com.onlineshop.user.User user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		double total = 0.0;
		Order order = Order.builder()
			.user(user).createdAt(Instant.now())
			.shipName(req.getName()).shipAddress(req.getAddress()).shipCity(req.getCity())
			.paymentMethod(req.getPaymentMethod()).paymentRef(req.getPaymentRef())
			.total(0.0).build();
		order = orderRepo.save(order);

		List<OrderItem> items = new ArrayList<>();
		for (OrderItemReq it : req.getItems()) {
			com.onlineshop.product.Product p = productRepo.findById(it.getProductId()).orElseThrow();
			OrderItem oi = OrderItem.builder()
				.order(order).product(p).quantity(it.getQuantity()).priceAtPurchase(p.getPrice()).build();
			items.add(oi);
			total += p.getPrice() * it.getQuantity();
		}
		order.setItems(items);
		order.setTotal(total);
		orderRepo.save(order);
		return Map.of("orderId", order.getId(), "total", total);
	}

	@GetMapping
	public List<Order> myOrders(@AuthenticationPrincipal UserDetails principal) {
		com.onlineshop.user.User user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		return orderRepo.findByUserOrderByCreatedAtDesc(user);
	}

	@GetMapping("/{id}")
	public Order get(@AuthenticationPrincipal UserDetails principal, @PathVariable Long id) {
		com.onlineshop.user.User user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		Order order = orderRepo.findById(id).orElseThrow();
		if (!order.getUser().getId().equals(user.getId())) throw new RuntimeException("Forbidden");
		return order;
	}
}
