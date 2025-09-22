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

	public record OrderItemReq(Long productId, Integer quantity) {}
	public record OrderReq(String name, String address, String city, String paymentMethod, String paymentRef,
						  List<OrderItemReq> items) {}

	@PostMapping
	public Map<String, Object> create(@AuthenticationPrincipal UserDetails principal, @RequestBody OrderReq req) {
		var user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		double total = 0.0;
		var order = Order.builder()
			.user(user).createdAt(Instant.now())
			.shipName(req.name()).shipAddress(req.address()).shipCity(req.city())
			.paymentMethod(req.paymentMethod()).paymentRef(req.paymentRef())
			.total(0.0).build();
		order = orderRepo.save(order);

		List<OrderItem> items = new ArrayList<>();
		for (var it : req.items()) {
			var p = productRepo.findById(it.productId()).orElseThrow();
			var oi = OrderItem.builder()
				.order(order).product(p).quantity(it.quantity()).priceAtPurchase(p.getPrice()).build();
			items.add(oi);
			total += p.getPrice() * it.quantity();
		}
		order.setItems(items);
		order.setTotal(total);
		orderRepo.save(order);
		return Map.of("orderId", order.getId(), "total", total);
	}

	@GetMapping
	public List<Order> myOrders(@AuthenticationPrincipal UserDetails principal) {
		var user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		return orderRepo.findByUserOrderByCreatedAtDesc(user);
	}

	@GetMapping("/{id}")
	public Order get(@AuthenticationPrincipal UserDetails principal, @PathVariable Long id) {
		var user = userRepo.findByEmail(principal.getUsername()).orElseThrow();
		var order = orderRepo.findById(id).orElseThrow();
		if (!order.getUser().getId().equals(user.getId())) throw new RuntimeException("Forbidden");
		return order;
	}
}
